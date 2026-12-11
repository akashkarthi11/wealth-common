package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Users screen: turn one user's sign-in off (active false) or back on.
public class UserActiveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String userId;
	private Boolean active;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}
}
