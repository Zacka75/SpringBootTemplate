package my.maven.project.bean.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UsersDto implements Serializable {
	
	private static final long serialVersionUID = -926775325027208664L;

    @JsonProperty("user_id")
	private Long id;
	
	private String username;
	
	private String password;
	
    private Boolean enable;
	
    @JsonProperty("group_id")
    private Long groupId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Boolean getEnable() {
		return enable;
	}

	public void setEnable(Boolean enable) {
		this.enable = enable;
	}

	public Long getGroupId() {
		return groupId;
	}

	public void setGroupId(Long groupId) {
		this.groupId = groupId;
	}
    
}
