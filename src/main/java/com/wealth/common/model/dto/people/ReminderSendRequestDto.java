package com.wealth.common.model.dto.people;

import java.io.Serializable;

// Emails the reminder to one person (personId) or, with no personId, to everyone who owes money and has an email address.
public class ReminderSendRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String personId;

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}
}
