package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// Asks for a short-lived ticket for one movie: scope is upload (admin, while uploading) or watch (admin or a member of an open party).
public class MovieTicketRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String scope;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getScope() {
		return scope;
	}

	public void setScope(String scope) {
		this.scope = scope;
	}
}
