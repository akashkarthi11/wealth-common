package com.wealth.common.model.dto.reward;

import java.io.Serializable;
import java.math.BigDecimal;

// One row of the Rewards screen: a card or a month, with what was credited, what is expected, and how many payments.
public class RewardLineDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String label;
	private BigDecimal credited;
	private BigDecimal expected;
	private int count;

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public BigDecimal getCredited() {
		return credited;
	}

	public void setCredited(BigDecimal credited) {
		this.credited = credited;
	}

	public BigDecimal getExpected() {
		return expected;
	}

	public void setExpected(BigDecimal expected) {
		this.expected = expected;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}
}
