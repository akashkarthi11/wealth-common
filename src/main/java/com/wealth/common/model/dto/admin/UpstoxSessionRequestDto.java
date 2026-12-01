package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The code Upstox gives after one sign-in (or the whole address it sent the user back to, which carries ?code=...).
public class UpstoxSessionRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String code;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}
}
