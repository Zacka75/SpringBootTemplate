package my.maven.project.approvazioni.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 07 Ottobre 2022
 * 
 */
public enum Status {
    PENDING(0),
    ERROR(1), 
    DONE(2),
    REJECTED(3);

    private final Integer statVal;

    Status(Integer statVal) {
        this.statVal = statVal;
    }

    public Integer getStatVal() {
        return statVal;
    }

}
