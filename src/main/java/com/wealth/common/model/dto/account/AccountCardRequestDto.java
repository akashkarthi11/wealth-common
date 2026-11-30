package com.wealth.common.model.dto.account;

import java.io.Serializable;
import java.math.BigDecimal;

// The credit limit, the billed amount and the unbilled amount of one of the caller's credit cards. An amount left out clears it.
public class AccountCardRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private BigDecimal creditLimit;
	private BigDecimal billedAmount;
	private BigDecimal unbilledAmount;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public BigDecimal getCreditLimit() {
		return creditLimit;
	}

	public void setCreditLimit(BigDecimal creditLimit) {
		this.creditLimit = creditLimit;
	}

	public BigDecimal getBilledAmount() {
		return billedAmount;
	}

	public void setBilledAmount(BigDecimal billedAmount) {
		this.billedAmount = billedAmount;
	}

	public BigDecimal getUnbilledAmount() {
		return unbilledAmount;
	}

	public void setUnbilledAmount(BigDecimal unbilledAmount) {
		this.unbilledAmount = unbilledAmount;
	}
}
