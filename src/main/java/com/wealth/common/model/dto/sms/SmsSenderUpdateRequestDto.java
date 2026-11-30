package com.wealth.common.model.dto.sms;

import java.io.Serializable;

// The admin changes the bank word or the sender name of one row.
public class SmsSenderUpdateRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String bank;
	private String sender;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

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
