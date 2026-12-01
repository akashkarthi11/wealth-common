package com.wealth.common.model.dto.bills;

import java.io.Serializable;

// Pauses, resumes or cancels one subscription. status: active, paused or cancelled.
public class SubscriptionStatusRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String status;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
