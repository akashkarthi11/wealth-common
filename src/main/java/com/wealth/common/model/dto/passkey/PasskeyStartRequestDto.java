package com.wealth.common.model.dto.passkey;

import java.io.Serializable;

// Starts a passkey ceremony. origin is the address the browser is on (https://host); the BSS accepts only the sites it lists.
public class PasskeyStartRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String origin;

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}
}
