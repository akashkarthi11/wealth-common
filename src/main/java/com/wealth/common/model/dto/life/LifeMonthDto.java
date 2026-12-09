package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.math.BigDecimal;

// One calendar month of AI Life's chart: money in, money spent, money invested and card or loan payments, each after own transfers and repeated rows are left out. partial marks the month still running.
public class LifeMonthDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String month;
	private BigDecimal income;
	private BigDecimal spending;
	private BigDecimal invested;
	private BigDecimal debtPaid;
	private boolean partial;

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public BigDecimal getIncome() {
		return income;
	}

	public void setIncome(BigDecimal income) {
		this.income = income;
	}

	public BigDecimal getSpending() {
		return spending;
	}

	public void setSpending(BigDecimal spending) {
		this.spending = spending;
	}

	public BigDecimal getInvested() {
		return invested;
	}

	public void setInvested(BigDecimal invested) {
		this.invested = invested;
	}

	public BigDecimal getDebtPaid() {
		return debtPaid;
	}

	public void setDebtPaid(BigDecimal debtPaid) {
		this.debtPaid = debtPaid;
	}

	public boolean isPartial() {
		return partial;
	}

	public void setPartial(boolean partial) {
		this.partial = partial;
	}
}
