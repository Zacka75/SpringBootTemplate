package my.maven.project.transaction_manager;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.transaction.xa.XAResource;

import bitronix.tm.resource.common.AbstractXAResourceHolder;
import bitronix.tm.resource.common.ResourceBean;
import bitronix.tm.resource.common.XAResourceHolder;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 *
 */
class XAResourceHolderImpl extends AbstractXAResourceHolder {

    private final XAResource resource;
    private final ResourceBean bean;

    /**
     * Create a new XAResourceHolderImpl for a particular XAResource
     * 
     * @param resource the required XAResource
     * @param bean the required ResourceBean
     */
    XAResourceHolderImpl(XAResource resource, ResourceBean bean) {
        this.resource = resource;
        this.bean = bean;
    }

    /**
     * {@inheritDoc}
     */
    @Override
	public XAResource getXAResource() {
        return resource;
    }

    /**
     * {@inheritDoc}
     */
    @Override
	public ResourceBean getResourceBean() {
        return bean;
    }

    /**
     * {@inheritDoc}
     */
    @Override
	public void close() throws Exception {
        throw new UnsupportedOperationException("XAResourceHolderImpl cannot be used with an XAPool");
    }

    /**
     * {@inheritDoc}
     */
    @Override
	public Object getConnectionHandle() throws Exception {
        throw new UnsupportedOperationException("XAResourceHolderImpl cannot be used with an XAPool");
    }

    /**
     * {@inheritDoc}
     */
    @Override
	public Date getLastReleaseDate() {
        throw new UnsupportedOperationException("XAResourceHolderImpl cannot be used with an XAPool");
    }

    /**
     * {@inheritDoc}
     */
    @Override
	public List<XAResourceHolder> getXAResourceHolders() {
        return Arrays.asList((XAResourceHolder) this);
    }
    
}
