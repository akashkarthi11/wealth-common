package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// One rule: this payee, in this kind, gets this category.
public class CategoryRuleDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String payee;
	private String kind;
	private String category;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
}
