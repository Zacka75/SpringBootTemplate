package my.maven.project.approvazioni.enums;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 10 Ottobre 2022
 * 
 */
public enum Roles {

	VIEWER("viewer"),
	ADVANCED("advanced"),
	ADMIN("admin"),
	OPERATOR("operator");
	
    private final String role;

    Roles(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

}
