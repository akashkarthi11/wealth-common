package com.wealth.common.model.dto.people;

import java.io.Serializable;
import java.math.BigDecimal;

// What the answer did: stored is false when the transaction was already decided, repayment tells which answer was kept, owed is what the person still owes after it.
public class RepaymentDecideResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean stored;
	private boolean repayment;
	private String person;
	private BigDecimal owed;

	public boolean isStored() {
		return stored;
	}

	public void setStored(boolean stored) {
		this.stored = stored;
	}

	public boolean isRepayment() {
		return repayment;
	}

	public void setRepayment(boolean repayment) {
		this.repayment = repayment;
	}

	public String getPerson() {
		return person;
	}

	public void setPerson(String person) {
		this.person = person;
	}

	public BigDecimal getOwed() {
		return owed;
	}

	public void setOwed(BigDecimal owed) {
		this.owed = owed;
	}
}
