package com.wealth.common.model.dto.sms;

import java.io.Serializable;
import java.util.List;

// The phone app reports what happened to the reminders it was given (the token is in the body, never in an address).
public class SmsSentRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String token;
	private SmsPhoneStatusDto status;
	private List<SmsSentResultDto> results;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public SmsPhoneStatusDto getStatus() {
		return status;
	}

	public void setStatus(SmsPhoneStatusDto status) {
		this.status = status;
	}

	public List<SmsSentResultDto> getResults() {
		return results;
	}

	public void setResults(List<SmsSentResultDto> results) {
		this.results = results;
	}
}
