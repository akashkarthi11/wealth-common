package com.wealth.common.model.dto.people;

import java.io.Serializable;

// Emails the reminder to one person (personId) or, with no personId, to everyone who owes money and has an email address.
public class ReminderSendRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String personId;
	// SMS only: the day (yyyy-MM-dd, IST) to send the reminder; empty or today means now.
	private String sendOn;

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public String getSendOn() {
		return sendOn;
	}

	public void setSendOn(String sendOn) {
		this.sendOn = sendOn;
	}
}
