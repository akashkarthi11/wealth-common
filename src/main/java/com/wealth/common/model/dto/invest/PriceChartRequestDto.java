package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// Which stock's stored daily closes to draw on the Price history screen.
public class PriceChartRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}
}
