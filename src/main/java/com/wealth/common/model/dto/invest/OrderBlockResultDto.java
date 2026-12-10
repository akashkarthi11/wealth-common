package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.List;

// The candles of one share and the order blocks found in them. bias is the direction of the latest break of structure: bullish, bearish or none.
public class OrderBlockResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String interval;
	private String bias;
	private double lastPrice;
	private String asOf;
	private List<OrderBlockBarDto> bars;
	private List<OrderBlockZoneDto> zones;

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

	public String getBias() {
		return bias;
	}

	public void setBias(String bias) {
		this.bias = bias;
	}

	public double getLastPrice() {
		return lastPrice;
	}

	public void setLastPrice(double lastPrice) {
		this.lastPrice = lastPrice;
	}

	public String getAsOf() {
		return asOf;
	}

	public void setAsOf(String asOf) {
		this.asOf = asOf;
	}

	public List<OrderBlockBarDto> getBars() {
		return bars;
	}

	public void setBars(List<OrderBlockBarDto> bars) {
		this.bars = bars;
	}

	public List<OrderBlockZoneDto> getZones() {
		return zones;
	}

	public void setZones(List<OrderBlockZoneDto> zones) {
		this.zones = zones;
	}
}
