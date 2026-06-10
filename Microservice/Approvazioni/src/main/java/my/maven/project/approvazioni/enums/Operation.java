package my.maven.project.approvazioni.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
public enum Operation {
	
    CREATE_CONF("C"),
    UPDATE_CONF("E"),
    DELETE_CONF("G");

    private final String operation;

    Operation(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }

}
