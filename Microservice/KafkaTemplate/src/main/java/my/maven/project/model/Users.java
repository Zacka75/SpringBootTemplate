package my.maven.project.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Users implements Serializable {
	
	private static final long serialVersionUID = -926775325027208664L;

//	@NotNull(message = "error.msg.518")
//	@NotNull(message = "Il campo userId è obbligatorio.")
	// SENZA I JsonProperty DA L'ECCEZIONE: Can't serialize data [my.maven.project.model.Users@6a671aa2] for topic [usersStream]
	@JsonProperty("userId") Long userId;
	@JsonProperty("username") String username;
	@JsonProperty("password") String password;
	
	public Users() {
		System.out.println("DEFAULT CONSTRUCTOR");
	}
	
	public Users(Long userId, String username, String password) {
		System.out.println("CUSTOM CONSTRUCTOR");
		this.userId = userId;
		this.username = username;
		this.password = password;
	}

	@Override
	public String toString() {
		return "Users [userId=" + userId + ", username=" + username + ", password=" + password + "]";
	}

}