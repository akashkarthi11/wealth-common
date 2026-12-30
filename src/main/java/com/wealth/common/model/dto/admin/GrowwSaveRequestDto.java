package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's own Groww details: an access token pasted by hand (good until 6 in the morning), or the API key (TOTP token) and TOTP secret from Groww Cloud for the automatic daily sign-in. Saved encrypted and never returned.
public class GrowwSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String token;
	private String apiKey;
	private String totpSecret;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getApiKey() {
		return apiKey;
	}

	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}

	public String getTotpSecret() {
		return totpSecret;
	}

	public void setTotpSecret(String totpSecret) {
		this.totpSecret = totpSecret;
	}
}
