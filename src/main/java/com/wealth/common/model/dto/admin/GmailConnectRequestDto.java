package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Where Google sends the browser back to (the UI callback page). Google only accepts an address registered on the OAuth client.
public class GmailConnectRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String redirectUri;
	// Which of the user's mailboxes this connects (1 to 5); left out means the first.
	private Integer slot;

	public Integer getSlot() {
		return slot;
	}

	public void setSlot(Integer slot) {
		this.slot = slot;
	}

	public String getRedirectUri() {
		return redirectUri;
	}

	public void setRedirectUri(String redirectUri) {
		this.redirectUri = redirectUri;
	}
}
