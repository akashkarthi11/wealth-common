package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Starts the price history fetch. fromDate (yyyy-MM-dd) is the first day to fetch closes from; empty means the automatic window.
public class BrokerHistoryRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String fromDate;

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
}
