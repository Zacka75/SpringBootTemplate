package my.maven.project.approvazioni.transaction_manager;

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

    XAResourceHolderImpl(XAResource resource, ResourceBean bean) {
        this.resource = resource;
        this.bean = bean;
    }

    @Override
	public XAResource getXAResource() {
        return resource;
    }

    @Override
	public ResourceBean getResourceBean() {
        return bean;
    }

    @Override
	public void close() throws Exception {
        throw new UnsupportedOperationException("XAResourceHolderImpl cannot be used with an XAPool");
    }

    @Override
	public Object getConnectionHandle() throws Exception {
        throw new UnsupportedOperationException("XAResourceHolderImpl cannot be used with an XAPool");
    }

    @Override
	public Date getLastReleaseDate() {
        throw new UnsupportedOperationException("XAResourceHolderImpl cannot be used with an XAPool");
    }

    @Override
	public List<XAResourceHolder> getXAResourceHolders() {
        return Arrays.asList((XAResourceHolder) this);
    }
    
}
