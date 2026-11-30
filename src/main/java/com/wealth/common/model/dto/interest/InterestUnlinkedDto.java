package com.wealth.common.model.dto.interest;

import java.io.Serializable;

// A savings, current or fixed-deposit account that has no interest set up yet.
public class InterestUnlinkedDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String bankName;
	private String accountName;
	private String maskedIdentifier;
	private String subtypeCode;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getMaskedIdentifier() {
		return maskedIdentifier;
	}

	public void setMaskedIdentifier(String maskedIdentifier) {
		this.maskedIdentifier = maskedIdentifier;
	}

	public String getSubtypeCode() {
		return subtypeCode;
	}

	public void setSubtypeCode(String subtypeCode) {
		this.subtypeCode = subtypeCode;
	}
}
