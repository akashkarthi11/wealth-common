package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// One category the caller uses: its name, the kind (group) it sits in and how many transactions carry it.
public class CategoryNameDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private String kind;
	private int count;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}
}
