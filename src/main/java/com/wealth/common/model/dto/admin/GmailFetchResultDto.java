package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.util.List;

// What one Gmail read did: the bank alert emails read, the transactions added to the review list, the ones already there, and the emails that were not a transaction alert.
// balancesSeen lists balances that an alert states (for example "slice ••3731: ₹40,535.49 on 18-Nov-26"); they are shown, never saved as the account balance.
public class GmailFetchResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int read;
	private int added;
	private int duplicates;
	// Alerts saved earlier without an account that now got one.
	private int mapped;
	private int skipped;
	// Alerts sent to the Data quality screen because they look like a duplicate or fake (not stored until the user decides).
	private int review;

	public int getReview() {
		return review;
	}

	public void setReview(int review) {
		this.review = review;
	}
	private List<String> balancesSeen;

	public int getRead() {
		return read;
	}

	public void setRead(int read) {
		this.read = read;
	}

	public int getAdded() {
		return added;
	}

	public void setAdded(int added) {
		this.added = added;
	}

	public int getMapped() {
		return mapped;
	}

	public void setMapped(int mapped) {
		this.mapped = mapped;
	}

	public int getDuplicates() {
		return duplicates;
	}

	public void setDuplicates(int duplicates) {
		this.duplicates = duplicates;
	}

	public int getSkipped() {
		return skipped;
	}

	public void setSkipped(int skipped) {
		this.skipped = skipped;
	}

	// Mails from the bank that were not turned into a transaction (subject lines, newest first, at most 10): a wording the reader does not know, or a mail the search did not take. Never silent.
	private List<String> unread = new java.util.ArrayList<>();

	public List<String> getUnread() {
		return unread;
	}

	public void setUnread(List<String> unread) {
		this.unread = unread;
	}

	public List<String> getBalancesSeen() {
		return balancesSeen;
	}

	public void setBalancesSeen(List<String> balancesSeen) {
		this.balancesSeen = balancesSeen;
	}
}
