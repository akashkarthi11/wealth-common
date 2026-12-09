package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// What a category change did: the category now on the transaction, the payee key, whether a rule was saved, how many earlier ones changed.
public class CategorySetResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String category;
	private String payee;
	private boolean ruleSaved;
	private int changed;

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
	}

	public boolean isRuleSaved() {
		return ruleSaved;
	}

	public void setRuleSaved(boolean ruleSaved) {
		this.ruleSaved = ruleSaved;
	}

	public int getChanged() {
		return changed;
	}

	public void setChanged(int changed) {
		this.changed = changed;
	}
}
