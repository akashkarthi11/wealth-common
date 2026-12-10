package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's own Upstox app: its api key, api secret and the redirect address registered for it in the Upstox developer account, and for the automatic sign-in the Upstox PIN and the TOTP secret (the setup key behind the authenticator code). A blank one keeps the saved value; the PIN and the secret are never returned.
public class UpstoxSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String apiKey;
	private String apiSecret;
	private String redirectUri;
	private String pin;
	private String totpSecret;

	public String getApiKey() {
		return apiKey;
	}

	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}

	public String getApiSecret() {
		return apiSecret;
	}

	public void setApiSecret(String apiSecret) {
		this.apiSecret = apiSecret;
	}

	public String getRedirectUri() {
		return redirectUri;
	}

	public void setRedirectUri(String redirectUri) {
		this.redirectUri = redirectUri;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getTotpSecret() {
		return totpSecret;
	}

	public void setTotpSecret(String totpSecret) {
		this.totpSecret = totpSecret;
	}
}
