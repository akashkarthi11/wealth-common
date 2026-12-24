package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// Change the category of one transaction; makeRule remembers it for the payee, alsoPast changes the earlier ones of that payee.
// kind (optional) is the group a money-out payment goes to: expense (Spending) or investment (Investments).
public class CategorySetRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String category;
	private boolean makeRule;
	private boolean alsoPast;
	private String kind;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public boolean isMakeRule() {
		return makeRule;
	}

	public void setMakeRule(boolean makeRule) {
		this.makeRule = makeRule;
	}

	public boolean isAlsoPast() {
		return alsoPast;
	}

	public void setAlsoPast(boolean alsoPast) {
		this.alsoPast = alsoPast;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}
}
