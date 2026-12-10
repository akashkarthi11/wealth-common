package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;

// One part of a bond's principal repaid before or at maturity: the day (YYYY-MM-DD) and the percent of the face value.
public class BondPartDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String dueOn;
	private BigDecimal percent;

	public String getDueOn() {
		return dueOn;
	}

	public void setDueOn(String dueOn) {
		this.dueOn = dueOn;
	}

	public BigDecimal getPercent() {
		return percent;
	}

	public void setPercent(BigDecimal percent) {
		this.percent = percent;
	}
}
