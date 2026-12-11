package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// A user and the role they have, for the admin's Users screen. No password, hash or token.
public class UserAccessDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String email;
	private String role;
	// False when the admin has deactivated the user: they cannot sign in.
	private boolean active = true;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
}
