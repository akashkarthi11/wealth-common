package com.wealth.common.model.dto.admin;

import java.io.Serializable;

public class RecordsRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	// Optional search text; matches the record's name or key.
	private String q;
	// Optional record id: returns that one record with its saved data; without it the list carries no data.
	private String id;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getQ() {
		return q;
	}

	public void setQ(String q) {
		this.q = q;
	}
}
