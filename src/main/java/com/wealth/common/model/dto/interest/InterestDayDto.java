package com.wealth.common.model.dto.interest;

import java.io.Serializable;
import java.math.BigDecimal;

// One day of interest worked out for one account (the ledger, corrections added in).
public class InterestDayDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String day;
	private BigDecimal amount;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
}
