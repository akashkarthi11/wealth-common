package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// Sends one voice set-up message to another member of the same party.
public class MoviePartySignalRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String partyId;
	private String to;
	private String kind;
	private String data;

	public String getPartyId() {
		return partyId;
	}

	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}
}
