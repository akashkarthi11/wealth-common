package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

// One stored daily close: the day and the closing price in rupees.
public class PriceCloseDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Timestamp day;
	private BigDecimal close;

	public Timestamp getDay() {
		return day;
	}

	public void setDay(Timestamp day) {
		this.day = day;
	}

	public BigDecimal getClose() {
		return close;
	}

	public void setClose(BigDecimal close) {
		this.close = close;
	}
}
