package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// A search of the stock list: text found at the start of the symbol or of a word in the name, and an optional exchange (NSE or BSE; empty means both).
public class StockSearchRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String query;
	private String exchange;

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}
}
