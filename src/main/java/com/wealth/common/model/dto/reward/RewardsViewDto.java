package com.wealth.common.model.dto.reward;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// The Rewards screen: totals, the breakdown by card and month, and the latest expected and credited items.
public class RewardsViewDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private BigDecimal credited;
	private BigDecimal creditedMonth;
	private BigDecimal expected;
	private BigDecimal expectedMonth;
	private BigDecimal expectedPoints;
	private List<RewardLineDto> accounts = new ArrayList<>();
	private List<RewardLineDto> months = new ArrayList<>();
	private List<RewardItemDto> expectedItems = new ArrayList<>();
	private List<RewardItemDto> creditedItems = new ArrayList<>();

	public BigDecimal getCredited() {
		return credited;
	}

	public void setCredited(BigDecimal credited) {
		this.credited = credited;
	}

	public BigDecimal getCreditedMonth() {
		return creditedMonth;
	}

	public void setCreditedMonth(BigDecimal creditedMonth) {
		this.creditedMonth = creditedMonth;
	}

	public BigDecimal getExpected() {
		return expected;
	}

	public void setExpected(BigDecimal expected) {
		this.expected = expected;
	}

	public BigDecimal getExpectedMonth() {
		return expectedMonth;
	}

	public void setExpectedMonth(BigDecimal expectedMonth) {
		this.expectedMonth = expectedMonth;
	}

	public BigDecimal getExpectedPoints() {
		return expectedPoints;
	}

	public void setExpectedPoints(BigDecimal expectedPoints) {
		this.expectedPoints = expectedPoints;
	}

	public List<RewardLineDto> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<RewardLineDto> accounts) {
		this.accounts = accounts;
	}

	public List<RewardLineDto> getMonths() {
		return months;
	}

	public void setMonths(List<RewardLineDto> months) {
		this.months = months;
	}

	public List<RewardItemDto> getExpectedItems() {
		return expectedItems;
	}

	public void setExpectedItems(List<RewardItemDto> expectedItems) {
		this.expectedItems = expectedItems;
	}

	public List<RewardItemDto> getCreditedItems() {
		return creditedItems;
	}

	public void setCreditedItems(List<RewardItemDto> creditedItems) {
		this.creditedItems = creditedItems;
	}
}
