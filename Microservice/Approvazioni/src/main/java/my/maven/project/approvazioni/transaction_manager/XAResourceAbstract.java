package my.maven.project.approvazioni.transaction_manager;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

import javax.transaction.xa.XAException;
import javax.transaction.xa.XAResource;
import javax.transaction.xa.Xid;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 * 
 */
@Slf4j
abstract class XAResourceAbstract implements XAResource, Serializable {

    private static final long serialVersionUID = 1L;
    
    protected static FileFilter executeFilter = new FileFilter() {
        @Override
        public boolean accept(File pathname) {
            return pathname.getName().toLowerCase().startsWith("exec.");
        }
    };

    protected int timeout = 300;
    
    protected abstract XAConnectionCallback getUnderlyingConnection();

    protected boolean isHandleRecoveryInternally() {
		return true;
	}

    protected abstract long getMinAgeOfTransactionBeforeRelevantForRecovery();

    protected abstract File getRecoveryStatePersistenceDirectory();

    @Override
    public void commit(Xid xid, boolean onePhase) throws XAException {
    	
        String s = XidImpl.asString(xid);
        
        log.info("COMMIT onePhase: {} - xid: {}", onePhase, s);

        try{
        	getUnderlyingConnection().commit(s);
            
            getUnderlyingConnection().cleanup();

        }catch(Exception e){
            log.error("Failed to COMMIT: {}", e);
            int var = XAException.XA_RETRY;
            throw new XAException(var);
        }
    }

	@Override
    public void end(Xid xid, int flags) throws XAException {
        
        String s = "-";
        if(flags == TMSUSPEND){
            s = "TMSUSPEND";
        }else if(flags == TMFAIL){
            s = "TMFAIL";
        }else if(flags == TMSUCCESS){
            s = "TMSUCCESS";
        }
        
        log.info("END flags=" + s + "(" + flags + ")" + "/" + XidImpl.asString(xid));
        
    }

    @Override
    public void forget(Xid xid) throws XAException {

    	log.info("FORGET " + XidImpl.asString(xid));
    	
    }

    @Override
    public int getTransactionTimeout() throws XAException {

        return timeout;
        
    }

    @Override
    public int prepare(Xid xid) throws XAException {

    	log.info("PREPARE " + XidImpl.asString(xid));

        if(!getUnderlyingConnection().wasExecuteSuccessful()){
            throw new XAException(XAException.XA_RBROLLBACK);
        }else{
            return XAResource.XA_OK;
        }
        
    }

    @Override
    public Xid[] recover(int flag) throws XAException {
    	
        List<Xid> xids = new ArrayList<Xid>();
        
        switch(flag) {
        case (XAResource.TMSTARTRSCAN):
            XAConnectionCallback callback = getUnderlyingConnection();
            if(callback != null){
                final String[] unfinishedTxIds;
                if(isHandleRecoveryInternally()){
                    unfinishedTxIds = getTransactionsInNeedOfRecovery();
                }else{
                    unfinishedTxIds = callback.getTransactionsInNeedOfRecovery();
                }
                if(unfinishedTxIds != null){
                    for(String txId : unfinishedTxIds){
                        log.info("recovery required for " + txId);
                        Xid xid = XidImpl.getXid(txId);
                        xids.add(xid);
                    }
                }
            }
            break;
        case (XAResource.TMENDRSCAN):
            break;
        case (XAResource.TMNOFLAGS):
            break;
        default:
        }

        return xids.toArray(new Xid[0]);
    }

    @Override
    public void rollback(Xid xid) throws XAException {
    	
        String s = XidImpl.asString(xid);
        
        log.info("ROLLBACK " + s);
        
        try{
        	getUnderlyingConnection().rollback(s);
            
            getUnderlyingConnection().cleanup();
        }catch(Exception e){
            log.error( "failed to rollback for txid " + s, e);
            throw new XAException(XAException.XA_RETRY);
        }
    }

	private String read(File f) throws NoSuchFileException {
        try{
            return new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
        }catch(NoSuchFileException e){
            throw e;
        }catch(IOException e){
            throw new RuntimeException("failed to read transaction state for file " + f.getAbsolutePath(), e);
        }
    }

    private String[] getTransactionsInNeedOfRecovery() {
        List<String> unfinishedTxs = new ArrayList<String>();
        for(File f : getRecoveryStatePersistenceDirectory().listFiles(executeFilter)){
            try {
                if(getFileAgeInMs(f) > getMinAgeOfTransactionBeforeRelevantForRecovery()){
                    String content = read(f);
                    unfinishedTxs.add(content);
                    log.info("Unfinished transaction found by generic resource adapter: " + f.getName());
                }
            } catch (NoSuchFileException e) {
            }
        }
        return unfinishedTxs.toArray(new String[0]);
    }

	private long getFileAgeInMs(File f) throws NoSuchFileException {
        try{
            BasicFileAttributes attr = Files.readAttributes(f.toPath(), BasicFileAttributes.class);
            return System.currentTimeMillis() - attr.creationTime().toMillis();
        }catch(NoSuchFileException e){
            throw e;
        }catch(IOException e){
            return Integer.MAX_VALUE; 
        }
    }

    @Override
    public boolean setTransactionTimeout(int timeout) throws XAException {

    	log.info("SET TRANSACTION TIMEOUT " + timeout);
    	
        this.timeout = timeout;

        return true;
        
    }

    @Override
    public void start(Xid xid, int flags) throws XAException {

        String s = XidImpl.asString(xid);

        log.info("START " + flags + "/" + s);

        getUnderlyingConnection().setCurrentTxId(s);
        
    }
}
