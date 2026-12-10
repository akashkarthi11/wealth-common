package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's INDstocks API token, generated at indstocks.com. Saved encrypted and never returned.
public class IndstocksSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String token;
	private String clientId;
	private String mpin;
	private String totpSecret;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getMpin() {
		return mpin;
	}

	public void setMpin(String mpin) {
		this.mpin = mpin;
	}

	public String getTotpSecret() {
		return totpSecret;
	}

	public void setTotpSecret(String totpSecret) {
		this.totpSecret = totpSecret;
	}
}
