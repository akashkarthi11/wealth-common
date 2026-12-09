package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// What changing this transaction's category could reach: its payee key, the earlier ones of that payee and kind, and the rule in force.
public class CategorySimilarDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String payee;
	private int count;
	// null when no rule exists
	private String ruleCategory;
	// true when the category belongs to another ledger and cannot be changed
	private boolean locked;

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public String getRuleCategory() {
		return ruleCategory;
	}

	public void setRuleCategory(String ruleCategory) {
		this.ruleCategory = ruleCategory;
	}

	public boolean isLocked() {
		return locked;
	}

	public void setLocked(boolean locked) {
		this.locked = locked;
	}
}
