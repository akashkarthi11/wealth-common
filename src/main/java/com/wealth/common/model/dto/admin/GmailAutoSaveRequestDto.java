package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's own switch for the timed Gmail read and how often each part runs (intervalMinutes: bank alerts, statementIntervalMinutes: statements). A value left out (null) keeps the saved one; at least one must be sent.
public class GmailAutoSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Boolean autoFetch;
	private Integer intervalMinutes;
	private Integer statementIntervalMinutes;

	public Integer getStatementIntervalMinutes() {
		return statementIntervalMinutes;
	}

	public void setStatementIntervalMinutes(Integer statementIntervalMinutes) {
		this.statementIntervalMinutes = statementIntervalMinutes;
	}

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
