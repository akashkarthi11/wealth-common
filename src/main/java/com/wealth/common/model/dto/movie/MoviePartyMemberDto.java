package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// One person on a party's allow-list (or the pick list for a new party); joined is true once they opened the party.
public class MoviePartyMemberDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String userId;
	private String name;
	private Boolean joined;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Boolean getJoined() {
		return joined;
	}

	public void setJoined(Boolean joined) {
		this.joined = joined;
	}
}
