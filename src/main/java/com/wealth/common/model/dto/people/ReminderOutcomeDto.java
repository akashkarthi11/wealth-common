package com.wealth.common.model.dto.people;

import java.io.Serializable;

// What happened for one person: sent, already_today, no_email, nothing_owed, failed or limit.
public class ReminderOutcomeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String personId;
	private String name;
	private String status;

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
