package com.wealth.common.model.dto.sms;

import java.io.Serializable;

// What the phone did with one reminder: sent (ok) or failed with a short reason.
public class SmsSentResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private boolean ok;
	private String error;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public boolean isOk() {
		return ok;
	}

	public void setOk(boolean ok) {
		this.ok = ok;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}
}
