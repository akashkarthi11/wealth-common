package com.wealth.common.model.dto.sms;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// One of the phone owner's banks in Wealth and the SMS sender names to read for it: the approved ones plus the owner's own pending suggestions.
public class SmsBankDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String bank;
	private List<String> senders = new ArrayList<>();
	private List<String> pending = new ArrayList<>();

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public List<String> getSenders() {
		return senders;
	}

	public void setSenders(List<String> senders) {
		this.senders = senders;
	}

	public List<String> getPending() {
		return pending;
	}

	public void setPending(List<String> pending) {
		this.pending = pending;
	}
}
