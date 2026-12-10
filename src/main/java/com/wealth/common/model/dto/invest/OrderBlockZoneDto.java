package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// One order block: type bullish or bearish; state fresh (price has not come back), mitigated (touched) or broken (closed through, not listed). index is the candle's place in bars.
public class OrderBlockZoneDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String type;
	private String state;
	private double low;
	private double high;
	private String time;
	private int index;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public double getLow() {
		return low;
	}

	public void setLow(double low) {
		this.low = low;
	}

	public double getHigh() {
		return high;
	}

	public void setHigh(double high) {
		this.high = high;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}
}
