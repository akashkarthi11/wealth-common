package com.wealth.common.model.dto.sms;

import java.io.Serializable;

// The admin approves or rejects one pending sender name.
public class SmsSenderDecideRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private boolean approve;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public boolean isApprove() {
		return approve;
	}

	public void setApprove(boolean approve) {
		this.approve = approve;
	}
}
