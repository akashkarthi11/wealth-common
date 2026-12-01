package com.wealth.common.model.dto.people;

import java.io.Serializable;

// What a transaction offers to remember about its sender: the name in its description and the UPI id when it has one, and the Lend person it already points to (empty when none).
public class AliasOptionsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String description;
	private String name;
	private String upi;
	private String personId;
	private String personName;

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUpi() {
		return upi;
	}

	public void setUpi(String upi) {
		this.upi = upi;
	}

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public String getPersonName() {
		return personName;
	}

	public void setPersonName(String personName) {
		this.personName = personName;
	}
}
