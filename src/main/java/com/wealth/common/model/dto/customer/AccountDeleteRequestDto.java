package com.wealth.common.model.dto.customer;

import java.io.Serializable;

// The signed-in user deletes their own account: their email as typed to confirm, and their current password. Never logged.
public class AccountDeleteRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String email;
	private String currentPassword;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCurrentPassword() {
		return currentPassword;
	}

	public void setCurrentPassword(String currentPassword) {
		this.currentPassword = currentPassword;
	}
}
