package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Which of the user's Gmail mailboxes a call is for (1 to 5); left out means the first.
public class GmailMailboxRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer slot;

	public Integer getSlot() {
		return slot;
	}

	public void setSlot(Integer slot) {
		this.slot = slot;
	}
}
