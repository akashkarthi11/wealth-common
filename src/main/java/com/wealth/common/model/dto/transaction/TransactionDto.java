package com.wealth.common.model.dto.transaction;

import java.io.Serializable;
import java.math.BigDecimal;

// One line of the activity list. account is a label (name and last digits, or Unassigned); inactive = marked as a duplicate or dismissed.
public class TransactionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String kind;
	private String category;
	private String description;
	private BigDecimal amount;
	private String accountId;
	private String account;
	private String occurredOn;
	// The exact time with seconds (ISO, UTC) when the source knew it (a bank SMS or mail); null for a statement row and for transactions saved before the column existed.
	private String occurredAt;
	private String externalRef;
	private String reviewStatus;
	private String duplicateOf;
	private boolean inactive;
	// A bill split made from this transaction: how many people share it, its state and its mode (equal or amounts); null when it has none.
	private int splitPeople;
	private String splitStatus;
	private String splitMode;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getOccurredOn() {
		return occurredOn;
	}

	public void setOccurredOn(String occurredOn) {
		this.occurredOn = occurredOn;
	}

	public String getOccurredAt() {
		return occurredAt;
	}

	public void setOccurredAt(String occurredAt) {
		this.occurredAt = occurredAt;
	}

	public String getExternalRef() {
		return externalRef;
	}

	public void setExternalRef(String externalRef) {
		this.externalRef = externalRef;
	}

	public String getReviewStatus() {
		return reviewStatus;
	}

	public void setReviewStatus(String reviewStatus) {
		this.reviewStatus = reviewStatus;
	}

	public String getDuplicateOf() {
		return duplicateOf;
	}

	public void setDuplicateOf(String duplicateOf) {
		this.duplicateOf = duplicateOf;
	}

	public int getSplitPeople() {
		return splitPeople;
	}

	public void setSplitPeople(int splitPeople) {
		this.splitPeople = splitPeople;
	}

	public String getSplitStatus() {
		return splitStatus;
	}

	public void setSplitStatus(String splitStatus) {
		this.splitStatus = splitStatus;
	}

	public String getSplitMode() {
		return splitMode;
	}

	public void setSplitMode(String splitMode) {
		this.splitMode = splitMode;
	}

	public boolean isInactive() {
		return inactive;
	}

	public void setInactive(boolean inactive) {
		this.inactive = inactive;
	}
}
