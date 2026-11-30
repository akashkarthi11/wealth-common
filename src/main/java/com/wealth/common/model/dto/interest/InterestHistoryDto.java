package com.wealth.common.model.dto.interest;

import java.io.Serializable;
import java.math.BigDecimal;

// One interest income entry (a day, a month to date, a period paid or a deposit payout).
public class InterestHistoryDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private BigDecimal amount;
	private String occurredOn;
	private String description;
	private String accountId;
	private String account;
	private String externalRef;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getOccurredOn() {
		return occurredOn;
	}

	public void setOccurredOn(String occurredOn) {
		this.occurredOn = occurredOn;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public String getExternalRef() {
		return externalRef;
	}

	public void setExternalRef(String externalRef) {
		this.externalRef = externalRef;
	}
}
