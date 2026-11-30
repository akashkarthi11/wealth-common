package com.wealth.common.model.dto.account;

import java.io.Serializable;

// The bill day and the payment due day of one of the caller's card or loan accounts, each a day of the month from 1 to 31. A day left out clears it.
public class AccountBillingRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private Integer billDay;
	private Integer dueDay;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public Integer getBillDay() {
		return billDay;
	}

	public void setBillDay(Integer billDay) {
		this.billDay = billDay;
	}

	public Integer getDueDay() {
		return dueDay;
	}

	public void setDueDay(Integer dueDay) {
		this.dueDay = dueDay;
	}
}
