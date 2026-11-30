package com.wealth.common.model.dto.sms;

import java.io.Serializable;

// The admin adds an approved sender name for a bank word directly.
public class SmsSenderAddRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String bank;
	private String sender;

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}
}
