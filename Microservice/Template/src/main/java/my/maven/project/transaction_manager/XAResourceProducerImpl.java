package my.maven.project.transaction_manager;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.StringRefAddr;
import javax.resource.ResourceException;
import javax.transaction.SystemException;
import javax.transaction.xa.XAResource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import bitronix.tm.internal.BitronixRuntimeException;
import bitronix.tm.internal.XAResourceHolderState;
import bitronix.tm.recovery.RecoveryException;
import bitronix.tm.resource.ResourceObjectFactory;
import bitronix.tm.resource.ResourceRegistrar;
import bitronix.tm.resource.common.RecoveryXAResourceHolder;
import bitronix.tm.resource.common.ResourceBean;
import bitronix.tm.resource.common.TransactionContextHelper;
import bitronix.tm.resource.common.XAResourceProducer;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 *
 */
public class XAResourceProducerImpl extends ResourceBean implements XAResourceProducer, TransactionAssistanceFactory {

    private static final long serialVersionUID = 1L;

    private static final Logger log = LoggerFactory.getLogger(XAResourceProducerImpl.class.getName());

    private static final ConcurrentMap<String, XAResourceProducerImpl> producers = new ConcurrentHashMap<String, XAResourceProducerImpl>();

    private volatile RecoveryXAResourceHolder recoveryXAResourceHolder;

	private XAResourceFactoryImpl msrFactory;

	private ConcurrentMap<XAResource, XAResourceHolderImpl> resourceHolders = new ConcurrentHashMap<XAResource, XAResourceHolderImpl>();

    public XAResourceProducerImpl() {
        setApplyTransactionTimeout(true);
    }

    /**
     * Register a (XA)Resource factory with BTM. 
     * 
     * @param msrFactory
     * 
     */
    public static void registerMicroserviceResourceFactory(XAResourceFactoryImpl msrFactory) {
    	XAResourceProducerImpl msResourceProducer = producers.get(msrFactory.getJndi());
        if (msResourceProducer == null) {
            msResourceProducer = new XAResourceProducerImpl();
            msResourceProducer.setUniqueName(msrFactory.getJndi());
            msResourceProducer.setFactory(msrFactory);

            producers.put(msrFactory.getJndi(), msResourceProducer);
            msResourceProducer.init();
        } else {
        	throw new IllegalStateException("already added a factory with the name " + msrFactory.getJndi() + "!");
        }
    }

    public void setFactory(XAResourceFactoryImpl msrFactory) {
		this.msrFactory = msrFactory;
	}

	/**
     * Unregister a resource factory from BTM.
     */
    public static void unregisterMicroserviceResourceFactory(String uniqueName) {
    	XAResourceProducerImpl msResourceProducer = producers.remove(uniqueName);

        if (msResourceProducer != null) {
            msResourceProducer.setFactory(null);
            msResourceProducer.close();
        } else {
            log.error("no Resource Factory registered with name " + uniqueName);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public XAResourceHolderState startRecovery() throws RecoveryException {
        if (recoveryXAResourceHolder != null) {
            throw new RecoveryException("recovery already in progress on " + this);
        }

        if (msrFactory == null) {
            throw new RecoveryException("no Resource Factory registered, recovery cannot be done on " + this);
        }

        recoveryXAResourceHolder = new RecoveryXAResourceHolder(new XAResourceHolderImpl(msrFactory.build(), this));
        return new XAResourceHolderState(recoveryXAResourceHolder, this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void endRecovery() throws RecoveryException {
        recoveryXAResourceHolder = null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setFailed(boolean failed) {
        // microservices dont support this
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public XAResourceHolderImpl findXAResourceHolder(XAResource xaResource) {
    	return this.resourceHolders.get(xaResource);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        try {
            ResourceRegistrar.register(this);
        } catch (RecoveryException ex) {
            throw new BitronixRuntimeException("error recovering " + this, ex);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void close() {
        ResourceRegistrar.unregister(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public XAResourceHolderImpl createPooledConnection(Object xaFactory, ResourceBean bean) throws Exception {
        throw new UnsupportedOperationException();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Reference getReference() throws NamingException {
        return new Reference(XAResourceProducerImpl.class.getName(), new StringRefAddr("uniqueName", getUniqueName()), ResourceObjectFactory.class.getName(), null);
    }

    @Override
    public String toString() {
        return "a XaResourceProducer with uniqueName " + getUniqueName();
    }

    @Override
    public TransactionAssistant getTransactionAssistant() throws ResourceException {
    	final XAResourceImpl microserviceResource = msrFactory.build();
    	final XAResourceHolderImpl resourceHolder = new XAResourceHolderImpl(microserviceResource, this);
    	resourceHolders.put(resourceHolder.getXAResource(), resourceHolder);
        try {
        	TransactionContextHelper.enlistInCurrentTransaction(resourceHolder);
		} catch (Exception e) {
			throw new ResourceException("Unable to enlist resource into transaction", e);
		}
        return new TransactionAssistant() {
			@Override
			public <T> T executeInActiveTransaction(ExecuteCallback<T> c) throws Exception {
				return microserviceResource.executeInActiveTransaction(c);
			}
			@Override
			public void close() {
	        	try {
					TransactionContextHelper.delistFromCurrentTransaction(resourceHolder);
				} catch (SystemException e) {
					throw new RuntimeException(e);
				}
	        	resourceHolders.remove(resourceHolder.getXAResource());
			}
		};
    }
    
    /** meant for testing only */
    static ConcurrentMap<String, XAResourceProducerImpl> getProducers() {
		return producers;
	}
    
    public XAResourceFactoryImpl getFactory() {
    	return this.msrFactory;
    }
    
}
