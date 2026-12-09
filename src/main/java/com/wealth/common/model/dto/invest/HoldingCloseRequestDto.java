package com.wealth.common.model.dto.invest;

import java.io.Serializable;

public class HoldingCloseRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String instrumentId;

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
}
