package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.math.BigDecimal;

// Adds a subscription (no id) or changes one. accountId is the paying account, empty when unknown.
public class SubscriptionRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String name;
	private BigDecimal amount;
	private String frequency;
	private String nextDueOn;
	private String accountId;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public String getNextDueOn() {
		return nextDueOn;
	}

	public void setNextDueOn(String nextDueOn) {
		this.nextDueOn = nextDueOn;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}
}
