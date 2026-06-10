package my.maven.project.bean.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 03 Marzo 2023
 * 
 */
public enum StoricoOperazioni {
	
    CREATE_USER("C"),
    UPDATE_USER("U"),
    DELETE_USER("G"),
    TOAPPROVE_CREATE_USER("B"),
    TOAPPROVE_UPDATE_USER("V"),
    TOAPPROVE_DELETE_USER("Z"),
    APPROVED_CREATE_USER("M"),
    APPROVED_UPDATE_USER("N"),
    APPROVED_DELETE_USER("O"),
    IMPORTED_USER("I"),
    EXPORTED_USER("E");

    private final String operation;

    StoricoOperazioni(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }

}
