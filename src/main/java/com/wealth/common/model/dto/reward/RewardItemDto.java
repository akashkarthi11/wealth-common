package com.wealth.common.model.dto.reward;

import java.io.Serializable;
import java.math.BigDecimal;

// One reward on the list: a cashback credit (a transaction) or an expected earning from an offer.
public class RewardItemDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String day;
	private String account;
	private String title;
	private BigDecimal amount;
	private BigDecimal benefit;
	private String kind;
	private String status;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDay() {
		return day;
	}

	public void setDay(String day) {
		this.day = day;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getBenefit() {
		return benefit;
	}

	public void setBenefit(BigDecimal benefit) {
		this.benefit = benefit;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
