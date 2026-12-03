package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;

// One listed share from the stock list (Angel One instrument master): where it trades, its Angel One token, symbol, name and lot and tick size.
public class StockDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String exchange;
	private String token;
	private String symbol;
	private String name;
	private Integer lotSize;
	private BigDecimal tickSize;

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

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

	public Integer getLotSize() {
		return lotSize;
	}

	public void setLotSize(Integer lotSize) {
		this.lotSize = lotSize;
	}

	public BigDecimal getTickSize() {
		return tickSize;
	}

	public void setTickSize(BigDecimal tickSize) {
		this.tickSize = tickSize;
	}
}
