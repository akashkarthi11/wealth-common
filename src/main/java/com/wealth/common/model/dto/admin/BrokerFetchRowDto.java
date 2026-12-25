package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// How the fetch of one broker ended. state: done, failed, sign_in_needed, not_connected or running. note is the short text the broker's own card shows, null when there is none.
public class BrokerFetchRowDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String provider;
	private String state;
	private String note;

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}
