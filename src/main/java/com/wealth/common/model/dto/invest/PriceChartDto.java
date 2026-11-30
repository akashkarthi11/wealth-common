package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The stored daily closes of one stock, oldest first, for the chart on the Price history screen.
public class PriceChartDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String name;
	private List<PriceCloseDto> closes = new ArrayList<>();

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<PriceCloseDto> getCloses() {
		return closes;
	}

	public void setCloses(List<PriceCloseDto> closes) {
		this.closes = closes;
	}
}
