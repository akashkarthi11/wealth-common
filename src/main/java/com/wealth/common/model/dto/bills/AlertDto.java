package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// One alert: a card or loan payment due, or a subscription's bill date, that is within 5 days or past and not paid. kind: card or subscription. daysLeft is negative once the date has passed. state: open (nothing found in the transactions) or check (one or more transactions may be the payment; the user picks).
public class AlertDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String kind;
	private String title;
	private String accountId;
	private String account;
	private String subscriptionId;
	private String dueOn;
	private int daysLeft;
	private BigDecimal amount;
	private String state;
	private List<AlertCandidateDto> candidates = new ArrayList<>();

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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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

	public String getSubscriptionId() {
		return subscriptionId;
	}

	public void setSubscriptionId(String subscriptionId) {
		this.subscriptionId = subscriptionId;
	}

	public String getDueOn() {
		return dueOn;
	}

	public void setDueOn(String dueOn) {
		this.dueOn = dueOn;
	}

	public int getDaysLeft() {
		return daysLeft;
	}

	public void setDaysLeft(int daysLeft) {
		this.daysLeft = daysLeft;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public List<AlertCandidateDto> getCandidates() {
		return candidates;
	}

	public void setCandidates(List<AlertCandidateDto> candidates) {
		this.candidates = candidates;
	}
}
