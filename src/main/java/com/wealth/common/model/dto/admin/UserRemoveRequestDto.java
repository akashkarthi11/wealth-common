package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Users screen: remove one user for good. The email is the one the admin typed to confirm; it must be that user's.
// forGood: keep no backup copy, for a person who asked for their account to be deleted.
public class UserRemoveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String userId;
	private String email;
	private Boolean forGood;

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

	public Boolean getForGood() {
		return forGood;
	}

	public void setForGood(Boolean forGood) {
		this.forGood = forGood;
	}
}
