package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;

// One investment of the user as the Tax screen shows it: bought but not taxed until sold. term is long / short / unknown (the buy date or the holding time rule is not known).
public class TaxHoldingDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String instrumentId;
	private String longTermFrom;
	private String symbol;
	private String name;
	private String assetClass;
	private String currency;
	private String accountCurrency;
	private BigDecimal quantity;
	private BigDecimal investedValue;
	private BigDecimal currentValue;
	private BigDecimal gain;
	private String boughtOn;
	private String closedOn;
	private String term;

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

	public String getAssetClass() {
		return assetClass;
	}

	public void setAssetClass(String assetClass) {
		this.assetClass = assetClass;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getAccountCurrency() {
		return accountCurrency;
	}

	public void setAccountCurrency(String accountCurrency) {
		this.accountCurrency = accountCurrency;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getInvestedValue() {
		return investedValue;
	}

	public void setInvestedValue(BigDecimal investedValue) {
		this.investedValue = investedValue;
	}

	public BigDecimal getCurrentValue() {
		return currentValue;
	}

	public void setCurrentValue(BigDecimal currentValue) {
		this.currentValue = currentValue;
	}

	public BigDecimal getGain() {
		return gain;
	}

	public void setGain(BigDecimal gain) {
		this.gain = gain;
	}

	public String getBoughtOn() {
		return boughtOn;
	}

	public void setBoughtOn(String boughtOn) {
		this.boughtOn = boughtOn;
	}

	public String getClosedOn() {
		return closedOn;
	}

	public void setClosedOn(String closedOn) {
		this.closedOn = closedOn;
	}

	public String getTerm() {
		return term;
	}

	public void setTerm(String term) {
		this.term = term;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getInstrumentId() {
		return instrumentId;
	}

	public void setInstrumentId(String instrumentId) {
		this.instrumentId = instrumentId;
	}

	public String getLongTermFrom() {
		return longTermFrom;
	}

	public void setLongTermFrom(String longTermFrom) {
		this.longTermFrom = longTermFrom;
	}
}
