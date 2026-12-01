package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The request token Zerodha gives after one sign-in (or the whole address it sent the user back to).
public class ZerodhaSessionRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String requestToken;

	public String getRequestToken() {
		return requestToken;
	}

	public void setRequestToken(String requestToken) {
		this.requestToken = requestToken;
	}
}
