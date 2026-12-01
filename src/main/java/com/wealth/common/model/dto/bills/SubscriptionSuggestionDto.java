package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.math.BigDecimal;

// A repeating charge found in the transactions that is not a subscription yet.
public class SubscriptionSuggestionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private BigDecimal amount;
	private String frequency;
	private String lastOn;
	private int count;
	private String accountId;
	private String account;
	private String nextDueOn;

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

	public String getLastOn() {
		return lastOn;
	}

	public void setLastOn(String lastOn) {
		this.lastOn = lastOn;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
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

	public String getNextDueOn() {
		return nextDueOn;
	}

	public void setNextDueOn(String nextDueOn) {
		this.nextDueOn = nextDueOn;
	}
}
