package com.wealth.common.model.dto.account;

import java.io.Serializable;

// range is 1M, 3M, 6M, 1Y or ALL.
public class NetWorthHistoryRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String range;

	public String getRange() {
		return range;
	}

	public void setRange(String range) {
		this.range = range;
	}
}
