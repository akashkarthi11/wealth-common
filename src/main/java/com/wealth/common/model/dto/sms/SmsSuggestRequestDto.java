package com.wealth.common.model.dto.sms;

// The phone app suggests a sender name for one of its owner's banks (the token is in the body, never in an address).
public class SmsSuggestRequestDto extends SmsTokenRequestDto {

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
