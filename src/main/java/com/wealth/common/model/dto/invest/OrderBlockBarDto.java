package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// One candle: time as Angel One gives it (Indian time), prices in rupees.
public class OrderBlockBarDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String time;
	private double open;
	private double high;
	private double low;
	private double close;
	private long volume;

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public double getOpen() {
		return open;
	}

	public void setOpen(double open) {
		this.open = open;
	}

	public double getHigh() {
		return high;
	}

	public void setHigh(double high) {
		this.high = high;
	}

	public double getLow() {
		return low;
	}

	public void setLow(double low) {
		this.low = low;
	}

	public double getClose() {
		return close;
	}

	public void setClose(double close) {
		this.close = close;
	}

	public long getVolume() {
		return volume;
	}

	public void setVolume(long volume) {
		this.volume = volume;
	}
}
