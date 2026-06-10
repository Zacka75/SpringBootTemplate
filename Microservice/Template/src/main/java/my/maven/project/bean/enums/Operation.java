package my.maven.project.bean.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
public enum Operation {
	
    CREATE_USER("C"),
    UPDATE_USER("E"),
    DELETE_USER("G");

    private final String operation;

    Operation(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }

}
