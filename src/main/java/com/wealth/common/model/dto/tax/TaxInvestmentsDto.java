package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// What the app knows about the user's investments for the Tax screen. Totals cover rupee holdings only (a foreign holding is listed, not added).
public class TaxInvestmentsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<TaxHoldingDto> holdings = new ArrayList<>();
	private List<TaxHoldingDto> closed = new ArrayList<>();
	private List<TaxIncomeLineDto> flows = new ArrayList<>();
	private BigDecimal invested;
	private BigDecimal currentValue;
	private BigDecimal gain;
	private int foreignCount;
	private int unpricedCount;
	private int unknownTermCount;

	public List<TaxHoldingDto> getHoldings() {
		return holdings;
	}

	public void setHoldings(List<TaxHoldingDto> holdings) {
		this.holdings = holdings;
	}

	public List<TaxHoldingDto> getClosed() {
		return closed;
	}

	public void setClosed(List<TaxHoldingDto> closed) {
		this.closed = closed;
	}

	public List<TaxIncomeLineDto> getFlows() {
		return flows;
	}

	public void setFlows(List<TaxIncomeLineDto> flows) {
		this.flows = flows;
	}

	public BigDecimal getInvested() {
		return invested;
	}

	public void setInvested(BigDecimal invested) {
		this.invested = invested;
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

	public int getForeignCount() {
		return foreignCount;
	}

	public void setForeignCount(int foreignCount) {
		this.foreignCount = foreignCount;
	}

	public int getUnpricedCount() {
		return unpricedCount;
	}

	public void setUnpricedCount(int unpricedCount) {
		this.unpricedCount = unpricedCount;
	}

	public int getUnknownTermCount() {
		return unknownTermCount;
	}

	public void setUnknownTermCount(int unknownTermCount) {
		this.unknownTermCount = unknownTermCount;
	}
}
