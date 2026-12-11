package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// The ticket the browser sends to the movie address with every chunk or stream request; baseUrl is empty while the movie address is not set up.
public class MovieTicketDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ticket;
	private String baseUrl;
	private int expiresInSeconds;

	public String getTicket() {
		return ticket;
	}

	public void setTicket(String ticket) {
		this.ticket = ticket;
	}

	public String getBaseUrl() {
		return baseUrl;
	}

	public void setBaseUrl(String baseUrl) {
		this.baseUrl = baseUrl;
	}

	public int getExpiresInSeconds() {
		return expiresInSeconds;
	}

	public void setExpiresInSeconds(int expiresInSeconds) {
		this.expiresInSeconds = expiresInSeconds;
	}
}
