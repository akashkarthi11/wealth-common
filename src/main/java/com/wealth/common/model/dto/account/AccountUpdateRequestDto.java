package com.wealth.common.model.dto.account;

import java.io.Serializable;

public class AccountUpdateRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String institution;
	private String name;
	private String maskedIdentifier;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getInstitution() {
		return institution;
	}

	public void setInstitution(String institution) {
		this.institution = institution;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMaskedIdentifier() {
		return maskedIdentifier;
	}

	public void setMaskedIdentifier(String maskedIdentifier) {
		this.maskedIdentifier = maskedIdentifier;
	}
}
