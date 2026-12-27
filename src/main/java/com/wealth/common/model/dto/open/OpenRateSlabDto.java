package com.wealth.common.model.dto.open;

import java.io.Serializable;
import java.math.BigDecimal;

// One step of a rate: percent a year on the part of the balance up to upTo (null: no upper limit).
public class OpenRateSlabDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private BigDecimal upTo;
	private BigDecimal percent;

	public BigDecimal getUpTo() { return upTo; }
	public void setUpTo(BigDecimal upTo) { this.upTo = upTo; }
	public BigDecimal getPercent() { return percent; }
	public void setPercent(BigDecimal percent) { this.percent = percent; }
}
