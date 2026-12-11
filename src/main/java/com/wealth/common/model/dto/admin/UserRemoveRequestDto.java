package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Users screen: remove one user for good. The email is the one the admin typed to confirm; it must be that user's.
public class UserRemoveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String userId;
	private String email;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
