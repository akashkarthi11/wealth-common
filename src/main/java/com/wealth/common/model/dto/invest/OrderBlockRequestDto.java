package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// Which share to scan and on which candles: ONE_DAY or FIFTEEN_MINUTE (empty = ONE_DAY).
public class OrderBlockRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String interval;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getInterval() {
		return interval;
	}

	public void setInterval(String interval) {
		this.interval = interval;
	}
}
