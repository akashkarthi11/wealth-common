package com.wealth.common.model.dto.tax;

import java.io.Serializable;

// The day the user bought one holding (empty clears it), so the Tax screen can tell short term from long term.
public class TaxHoldingDateDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int taxYear;
	private String accountId;
	private String instrumentId;
	private String boughtOn;

	public int getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(int taxYear) {
		this.taxYear = taxYear;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getInstrumentId() {
		return instrumentId;
	}

	public void setInstrumentId(String instrumentId) {
		this.instrumentId = instrumentId;
	}

	public String getBoughtOn() {
		return boughtOn;
	}

	public void setBoughtOn(String boughtOn) {
		this.boughtOn = boughtOn;
	}
}
