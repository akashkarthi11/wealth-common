package com.wealth.common.model.dto.people;

import java.io.Serializable;
import java.math.BigDecimal;

// Money that came in from a person who owes the user: it may be a repayment. The user answers Yes (it becomes a paid-back line) or No (it is not asked again).
public class PossibleRepaymentDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String transactionId;
	private String personId;
	private String personName;
	private BigDecimal amount;
	private String day;
	private String description;
	// What the person owed when the list was made
	private BigDecimal owed;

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

	public String getPersonName() {
		return personName;
	}

	public void setPersonName(String personName) {
		this.personName = personName;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getOwed() {
		return owed;
	}

	public void setOwed(BigDecimal owed) {
		this.owed = owed;
	}
}
