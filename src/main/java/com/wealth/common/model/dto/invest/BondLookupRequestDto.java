package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// What to look up: the ISIN of a bond, or its name.
public class BondLookupRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String query;

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}
}
