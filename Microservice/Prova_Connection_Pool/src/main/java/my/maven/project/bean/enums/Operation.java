package my.maven.project.bean.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
public enum Operation {
	
//    DELETE_APP("A"),
    CREATE_CONF("C"),
    UPDATE_CONF("E"),
    DELETE_CONF("G");
//    MODIFY_DISTRO("D"),
//    FINISH_DISTRO("F");

    private final String operation;

    Operation(String operation) {
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }

}
