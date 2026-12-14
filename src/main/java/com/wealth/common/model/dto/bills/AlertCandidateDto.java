package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.math.BigDecimal;

// A transaction that may be the payment an alert waits for.
public class AlertCandidateDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String transactionId;
	private String day;
	private String description;
	private BigDecimal amount;
	private String account;
	private String linkedOn;

	// The date of the bill this payment is already linked to, or null when it is free.
	public String getLinkedOn() {
		return linkedOn;
	}

	public void setLinkedOn(String linkedOn) {
		this.linkedOn = linkedOn;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}
}
