package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

// The cash of one broker account as the broker last reported it (an estimate), and when that amount was first seen.
public class BrokerCashDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String broker;
	private BigDecimal amount;
	private Timestamp asOf;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getBroker() {
		return broker;
	}

	public void setBroker(String broker) {
		this.broker = broker;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Timestamp getAsOf() {
		return asOf;
	}

	public void setAsOf(Timestamp asOf) {
		this.asOf = asOf;
	}
}
