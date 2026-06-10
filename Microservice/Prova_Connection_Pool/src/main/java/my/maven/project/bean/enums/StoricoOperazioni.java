package my.maven.project.bean.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 03 Marzo 2023
 * 
 */
public enum StoricoOperazioni {
	
    CREATE_CONF("C"),
    UPDATE_CONF("U"),
    DELETE_CONF("G"),
    TOAPPROVE_CREATE_CONF("B"),
    TOAPPROVE_UPDATE_CONF("V"),
    TOAPPROVE_DELETE_CONF("Z"),
    APPROVED_CREATE_CONF("M"),
    APPROVED_UPDATE_CONF("N"),
    APPROVED_DELETE_CONF("O"),
    IMPORTED_CONF("I"),
    EXPORTED_CONF("E");

    private final String operation;

    StoricoOperazioni(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }

}
