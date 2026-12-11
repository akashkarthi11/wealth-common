package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// Names one party.
public class MoviePartyIdRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String partyId;

	public String getPartyId() {
		return partyId;
	}

	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}
}
