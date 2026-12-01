package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.math.BigDecimal;

// One subscription: what it costs, how often, when the next payment is due and from which account.
public class SubscriptionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String name;
	private BigDecimal amount;
	private String frequency;
	private String status;
	private String nextDueOn;
	private String accountId;
	private String account;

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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}
}
