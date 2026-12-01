package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's own Upstox app: its api key, api secret and the redirect address registered for it in the Upstox developer account. A blank one keeps the saved value.
public class UpstoxSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String apiKey;
	private String apiSecret;
	private String redirectUri;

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
}
