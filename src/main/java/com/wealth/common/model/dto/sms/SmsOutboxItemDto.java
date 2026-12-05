package com.wealth.common.model.dto.sms;

import java.io.Serializable;

// One reminder the phone is asked to send: where, and the exact text.
public class SmsOutboxItemDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String to;
	private String body;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}
}
