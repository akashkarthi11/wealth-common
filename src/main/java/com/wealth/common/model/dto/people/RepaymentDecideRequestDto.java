package com.wealth.common.model.dto.people;

import java.io.Serializable;

// The answer to "is this money a repayment from this person?": true adds a paid-back line linked to the transaction, false means it is not a repayment and it is not asked again.
public class RepaymentDecideRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String transactionId;
	private String personId;
	private Boolean repayment;

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public Boolean getRepayment() {
		return repayment;
	}

	public void setRepayment(Boolean repayment) {
		this.repayment = repayment;
	}
}
