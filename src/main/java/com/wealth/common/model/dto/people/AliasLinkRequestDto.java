package com.wealth.common.model.dto.people;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Links the sender of a transaction to a Lend person: each chosen alias (the name and or the UPI id the transaction offers) is remembered for that person, so the next money from the same sender is recognised.
public class AliasLinkRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String transactionId;
	private String personId;
	private List<String> aliases = new ArrayList<>();

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public List<String> getAliases() {
		return aliases;
	}

	public void setAliases(List<String> aliases) {
		this.aliases = aliases;
	}
}
