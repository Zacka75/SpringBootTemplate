package my.maven.project.approvazioni.transaction_manager;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Febbraio 2023
 *
 */
public class XAResourceFactoryImpl {
	
	private String jndi = null;

	private CommitRollbackCallback commitRollbackCallback = null;
	
	public XAResourceFactoryImpl(String jndi, CommitRollbackCallback commitRollbackCallback) {
		this.jndi = jndi;
		this.commitRollbackCallback = commitRollbackCallback;
	}
	
	public XAResourceImpl build() {
		XAResourceImpl msr = new XAResourceImpl(jndi, new XAConnectionCallbackImpl() {

			private static final long serialVersionUID = 4075815256687838670L;
			
			@Override
			public void rollback(String txid) throws Exception {
				commitRollbackCallback.rollback(txid);
			}
			
			@Override
			public void commit(String txid) throws Exception {
				commitRollbackCallback.commit(txid);
			}
			
		});
		return msr;
	}
	
	public String getJndi() {
		return jndi;
	}

	public CommitRollbackCallback getCommitRollbackCallback() {
		return commitRollbackCallback;
	}

}
