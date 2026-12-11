package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// What to do with one movie: action is archive, restore or delete.
public class MovieActionRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String action;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
}
