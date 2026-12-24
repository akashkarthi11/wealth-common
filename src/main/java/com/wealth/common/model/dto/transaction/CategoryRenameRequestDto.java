package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// Rename a category of one kind for every transaction and rule of the caller; when the new name already exists the two become one (a merge).
// toKind (optional) also moves it to the other money-out group: expense (Spending) or investment (Investments).
public class CategoryRenameRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String kind;
	private String from;
	private String to;
	private String toKind;

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getToKind() {
		return toKind;
	}

	public void setToKind(String toKind) {
		this.toKind = toKind;
	}
}
