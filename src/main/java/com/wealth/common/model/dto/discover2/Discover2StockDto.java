package com.wealth.common.model.dto.discover2;

import java.io.Serializable;
import java.math.BigDecimal;

// A share of the AI Discover 2 shortlist and where it stands.
public class Discover2StockDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String name;
	private String sector;
	private String status;
	private BigDecimal screenScore;
	private String note;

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

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public BigDecimal getScreenScore() {
		return screenScore;
	}

	public void setScreenScore(BigDecimal screenScore) {
		this.screenScore = screenScore;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}
