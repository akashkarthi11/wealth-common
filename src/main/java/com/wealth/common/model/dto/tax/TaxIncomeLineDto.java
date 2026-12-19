package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;

// One kind of income found in the user's transactions for the tax year; counted = false means it is shown but left out of the tax.
public class TaxIncomeLineDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String key;
	private String label;
	private String note;
	private BigDecimal amount;
	private int count;
	private boolean counted;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public boolean isCounted() {
		return counted;
	}

	public void setCounted(boolean counted) {
		this.counted = counted;
	}
}
