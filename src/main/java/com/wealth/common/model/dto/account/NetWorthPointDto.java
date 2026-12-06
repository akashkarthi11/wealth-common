package com.wealth.common.model.dto.account;

import java.io.Serializable;
import java.math.BigDecimal;

// The net worth of one day; source is nightly (a saved day) or backfill (rebuilt from balances, holdings not included).
public class NetWorthPointDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String date;
	private BigDecimal casa;
	private BigDecimal investment;
	private BigDecimal liability;
	private BigDecimal netWorth;
	private String source;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public BigDecimal getCasa() {
		return casa;
	}

	public void setCasa(BigDecimal casa) {
		this.casa = casa;
	}

	public BigDecimal getInvestment() {
		return investment;
	}

	public void setInvestment(BigDecimal investment) {
		this.investment = investment;
	}

	public BigDecimal getLiability() {
		return liability;
	}

	public void setLiability(BigDecimal liability) {
		this.liability = liability;
	}

	public BigDecimal getNetWorth() {
		return netWorth;
	}

	public void setNetWorth(BigDecimal netWorth) {
		this.netWorth = netWorth;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}
}
