package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.sql.Timestamp;

// One held stock on the Price history screen: the daily closes stored for it (how many, the oldest and the newest) and the other prices stored (the live prices read with the holdings).
public class PriceHistoryRowDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String name;
	private String exchange;
	private int days;
	private Timestamp firstDay;
	private Timestamp lastDay;
	private int otherRows;
	private Timestamp otherLast;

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

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public Timestamp getFirstDay() {
		return firstDay;
	}

	public void setFirstDay(Timestamp firstDay) {
		this.firstDay = firstDay;
	}

	public Timestamp getLastDay() {
		return lastDay;
	}

	public void setLastDay(Timestamp lastDay) {
		this.lastDay = lastDay;
	}

	public int getOtherRows() {
		return otherRows;
	}

	public void setOtherRows(int otherRows) {
		this.otherRows = otherRows;
	}

	public Timestamp getOtherLast() {
		return otherLast;
	}

	public void setOtherLast(Timestamp otherLast) {
		this.otherLast = otherLast;
	}
}
