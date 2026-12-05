package com.wealth.common.model.dto.people;

import java.io.Serializable;

// What happened for one person: sent, queued (SMS), already_today, no_email, no_mobile, nothing_owed, phone_offline, daily_limit, failed or limit. id is the queued SMS's id.
public class ReminderOutcomeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String personId;
	private String name;
	private String status;
	private String id;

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
