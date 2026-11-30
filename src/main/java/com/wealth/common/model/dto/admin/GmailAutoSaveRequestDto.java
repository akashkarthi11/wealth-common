package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's own switch for the timed Gmail read and how often it runs. A value left out (null) keeps the saved one; at least one must be sent.
public class GmailAutoSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Boolean autoFetch;
	private Integer intervalMinutes;

	public Boolean getAutoFetch() {
		return autoFetch;
	}

	public void setAutoFetch(Boolean autoFetch) {
		this.autoFetch = autoFetch;
	}

	public Integer getIntervalMinutes() {
		return intervalMinutes;
	}

	public void setIntervalMinutes(Integer intervalMinutes) {
		this.intervalMinutes = intervalMinutes;
	}
}
