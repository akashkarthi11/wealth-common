package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The user's own Kite Connect app: its api key and api secret. A blank one keeps the saved value.
public class ZerodhaSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String apiKey;
	private String apiSecret;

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
}
