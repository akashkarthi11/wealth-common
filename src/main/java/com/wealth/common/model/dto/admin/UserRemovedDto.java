package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// What a removal deleted: the user's email, and how many tables and rows went. No record content.
public class UserRemovedDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String email;
	private int tables;
	private long rows;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getTables() {
		return tables;
	}

	public void setTables(int tables) {
		this.tables = tables;
	}

	public long getRows() {
		return rows;
	}

	public void setRows(long rows) {
		this.rows = rows;
	}
}
