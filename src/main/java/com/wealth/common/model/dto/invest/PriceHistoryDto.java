package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.List;

// The Price history screen: every stock anyone holds and what daily price history is stored for it, the same list for every user. everyone = the caller is an admin (who may fetch or update the history).
// source = where the daily closes come from; minDays = how many closes make a history long enough
// for the technical figures (a 200 day average needs 200).
public class PriceHistoryDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String source;
	private int minDays;
	// true when the list is every stock held by anyone (an admin); false when it is only the caller's own.
	private boolean everyone;
	private List<PriceHistoryRowDto> stocks;

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public int getMinDays() {
		return minDays;
	}

	public void setMinDays(int minDays) {
		this.minDays = minDays;
	}

	public boolean isEveryone() {
		return everyone;
	}

	public void setEveryone(boolean everyone) {
		this.everyone = everyone;
	}

	public List<PriceHistoryRowDto> getStocks() {
		return stocks;
	}

	public void setStocks(List<PriceHistoryRowDto> stocks) {
		this.stocks = stocks;
	}
}
