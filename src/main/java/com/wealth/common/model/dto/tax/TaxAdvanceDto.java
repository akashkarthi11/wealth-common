package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;

// One advance-tax date: the share of the year's tax due by then.
public class TaxAdvanceDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String dueOn;
	private int percent;
	private BigDecimal amount;
	private boolean passed;

	public String getDueOn() {
		return dueOn;
	}

	public void setDueOn(String dueOn) {
		this.dueOn = dueOn;
	}

	public int getPercent() {
		return percent;
	}

	public void setPercent(int percent) {
		this.percent = percent;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public boolean isPassed() {
		return passed;
	}

	public void setPassed(boolean passed) {
		this.passed = passed;
	}
}
