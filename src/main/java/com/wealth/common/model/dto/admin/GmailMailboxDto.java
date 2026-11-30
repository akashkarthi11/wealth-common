package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.sql.Timestamp;

// One connected Gmail mailbox of the user: its number (1 to 5), the masked address and the result of its last read or test ("ok" or "failed", null when never checked). Never a token.
public class GmailMailboxDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int slot;
	private String email;
	private String status;
	private Timestamp checkedAt;

	public int getSlot() {
		return slot;
	}

	public void setSlot(int slot) {
		this.slot = slot;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getCheckedAt() {
		return checkedAt;
	}

	public void setCheckedAt(Timestamp checkedAt) {
		this.checkedAt = checkedAt;
	}
}
