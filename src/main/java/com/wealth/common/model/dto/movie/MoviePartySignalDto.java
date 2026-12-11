package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// One voice set-up message from one party member to another (hello, offer, answer, candidate or bye); data is the browser's JSON text, passed on untouched.
public class MoviePartySignalDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String from;
	private String kind;
	private String data;

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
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
