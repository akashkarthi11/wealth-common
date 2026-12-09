package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

// The AI Life screen for the signed-in user: the last 30 days against the usual 30 days, the months, the spending groups, where the money stands, what was left out of the count, the findings
// and the saved plan. Every figure is worked out by rule from the user's own rows; only the plan's wording comes from the AI.
public class LifeViewDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Timestamp asOf;
	private boolean agentReady;
	private int historyDays;
	private String fromDay;
	private String toDay;
	private BigDecimal income30;
	private BigDecimal spending30;
	private BigDecimal invested30;
	private BigDecimal debtPaid30;
	private BigDecimal fromPeople30;
	private BigDecimal refunds30;
	private BigDecimal usualIncome;
	private BigDecimal usualSpending;
	private int rateDays;
	private BigDecimal incomePerMonth;
	private BigDecimal spendingPerMonth;
	private BigDecimal savingsRate;
	private BigDecimal keepGoal;
	private BigDecimal emergencyGap;
	private BigDecimal emergencyMonths;
	private BigDecimal cashMonths;
	private BigDecimal cash;
	private BigDecimal investments;
	private BigDecimal liabilities;
	private BigDecimal netWorth;
	private BigDecimal owedToYou;
	private int overduePeople;
	private BigDecimal cardLimit;
	private BigDecimal cardUsed;
	private BigDecimal cardBilled;
	private String nextCardDue;
	private BigDecimal holdingsValue;
	private BigDecimal holdingsGain;
	private String largestHolding;
	private BigDecimal largestHoldingShare;
	private int copies;
	private BigDecimal copiesAmount;
	private int ownTransfers;
	private BigDecimal ownTransfersAmount;
	private BigDecimal ungroupedAmount;
	private BigDecimal ungroupedShare;
	private int pendingReview;
	private int rowsRead;
	private List<LifeMonthDto> months = new ArrayList<>();
	private List<LifeGroupDto> groups = new ArrayList<>();
	private List<LifeFindingDto> findings = new ArrayList<>();
	private LifePlanDto plan;

	public Timestamp getAsOf() {
		return asOf;
	}

	public void setAsOf(Timestamp asOf) {
		this.asOf = asOf;
	}

	public boolean isAgentReady() {
		return agentReady;
	}

	public void setAgentReady(boolean agentReady) {
		this.agentReady = agentReady;
	}

	public int getHistoryDays() {
		return historyDays;
	}

	public void setHistoryDays(int historyDays) {
		this.historyDays = historyDays;
	}

	public String getFromDay() {
		return fromDay;
	}

	public void setFromDay(String fromDay) {
		this.fromDay = fromDay;
	}

	public String getToDay() {
		return toDay;
	}

	public void setToDay(String toDay) {
		this.toDay = toDay;
	}

	public BigDecimal getIncome30() {
		return income30;
	}

	public void setIncome30(BigDecimal income30) {
		this.income30 = income30;
	}

	public BigDecimal getSpending30() {
		return spending30;
	}

	public void setSpending30(BigDecimal spending30) {
		this.spending30 = spending30;
	}

	public BigDecimal getInvested30() {
		return invested30;
	}

	public void setInvested30(BigDecimal invested30) {
		this.invested30 = invested30;
	}

	public BigDecimal getDebtPaid30() {
		return debtPaid30;
	}

	public void setDebtPaid30(BigDecimal debtPaid30) {
		this.debtPaid30 = debtPaid30;
	}

	public BigDecimal getFromPeople30() {
		return fromPeople30;
	}

	public void setFromPeople30(BigDecimal fromPeople30) {
		this.fromPeople30 = fromPeople30;
	}

	public BigDecimal getRefunds30() {
		return refunds30;
	}

	public void setRefunds30(BigDecimal refunds30) {
		this.refunds30 = refunds30;
	}

	public BigDecimal getUsualIncome() {
		return usualIncome;
	}

	public void setUsualIncome(BigDecimal usualIncome) {
		this.usualIncome = usualIncome;
	}

	public BigDecimal getUsualSpending() {
		return usualSpending;
	}

	public void setUsualSpending(BigDecimal usualSpending) {
		this.usualSpending = usualSpending;
	}

	public int getRateDays() {
		return rateDays;
	}

	public void setRateDays(int rateDays) {
		this.rateDays = rateDays;
	}

	public BigDecimal getIncomePerMonth() {
		return incomePerMonth;
	}

	public void setIncomePerMonth(BigDecimal incomePerMonth) {
		this.incomePerMonth = incomePerMonth;
	}

	public BigDecimal getSpendingPerMonth() {
		return spendingPerMonth;
	}

	public void setSpendingPerMonth(BigDecimal spendingPerMonth) {
		this.spendingPerMonth = spendingPerMonth;
	}

	public BigDecimal getSavingsRate() {
		return savingsRate;
	}

	public void setSavingsRate(BigDecimal savingsRate) {
		this.savingsRate = savingsRate;
	}

	public BigDecimal getKeepGoal() {
		return keepGoal;
	}

	public void setKeepGoal(BigDecimal keepGoal) {
		this.keepGoal = keepGoal;
	}

	public BigDecimal getEmergencyGap() {
		return emergencyGap;
	}

	public void setEmergencyGap(BigDecimal emergencyGap) {
		this.emergencyGap = emergencyGap;
	}

	public BigDecimal getEmergencyMonths() {
		return emergencyMonths;
	}

	public void setEmergencyMonths(BigDecimal emergencyMonths) {
		this.emergencyMonths = emergencyMonths;
	}

	public BigDecimal getCashMonths() {
		return cashMonths;
	}

	public void setCashMonths(BigDecimal cashMonths) {
		this.cashMonths = cashMonths;
	}

	public BigDecimal getCash() {
		return cash;
	}

	public void setCash(BigDecimal cash) {
		this.cash = cash;
	}

	public BigDecimal getInvestments() {
		return investments;
	}

	public void setInvestments(BigDecimal investments) {
		this.investments = investments;
	}

	public BigDecimal getLiabilities() {
		return liabilities;
	}

	public void setLiabilities(BigDecimal liabilities) {
		this.liabilities = liabilities;
	}

	public BigDecimal getNetWorth() {
		return netWorth;
	}

	public void setNetWorth(BigDecimal netWorth) {
		this.netWorth = netWorth;
	}

	public BigDecimal getOwedToYou() {
		return owedToYou;
	}

	public void setOwedToYou(BigDecimal owedToYou) {
		this.owedToYou = owedToYou;
	}

	public int getOverduePeople() {
		return overduePeople;
	}

	public void setOverduePeople(int overduePeople) {
		this.overduePeople = overduePeople;
	}

	public BigDecimal getCardLimit() {
		return cardLimit;
	}

	public void setCardLimit(BigDecimal cardLimit) {
		this.cardLimit = cardLimit;
	}

	public BigDecimal getCardUsed() {
		return cardUsed;
	}

	public void setCardUsed(BigDecimal cardUsed) {
		this.cardUsed = cardUsed;
	}

	public BigDecimal getCardBilled() {
		return cardBilled;
	}

	public void setCardBilled(BigDecimal cardBilled) {
		this.cardBilled = cardBilled;
	}

	public String getNextCardDue() {
		return nextCardDue;
	}

	public void setNextCardDue(String nextCardDue) {
		this.nextCardDue = nextCardDue;
	}

	public BigDecimal getHoldingsValue() {
		return holdingsValue;
	}

	public void setHoldingsValue(BigDecimal holdingsValue) {
		this.holdingsValue = holdingsValue;
	}

	public BigDecimal getHoldingsGain() {
		return holdingsGain;
	}

	public void setHoldingsGain(BigDecimal holdingsGain) {
		this.holdingsGain = holdingsGain;
	}

	public String getLargestHolding() {
		return largestHolding;
	}

	public void setLargestHolding(String largestHolding) {
		this.largestHolding = largestHolding;
	}

	public BigDecimal getLargestHoldingShare() {
		return largestHoldingShare;
	}

	public void setLargestHoldingShare(BigDecimal largestHoldingShare) {
		this.largestHoldingShare = largestHoldingShare;
	}

	public int getCopies() {
		return copies;
	}

	public void setCopies(int copies) {
		this.copies = copies;
	}

	public BigDecimal getCopiesAmount() {
		return copiesAmount;
	}

	public void setCopiesAmount(BigDecimal copiesAmount) {
		this.copiesAmount = copiesAmount;
	}

	public int getOwnTransfers() {
		return ownTransfers;
	}

	public void setOwnTransfers(int ownTransfers) {
		this.ownTransfers = ownTransfers;
	}

	public BigDecimal getOwnTransfersAmount() {
		return ownTransfersAmount;
	}

	public void setOwnTransfersAmount(BigDecimal ownTransfersAmount) {
		this.ownTransfersAmount = ownTransfersAmount;
	}

	public BigDecimal getUngroupedAmount() {
		return ungroupedAmount;
	}

	public void setUngroupedAmount(BigDecimal ungroupedAmount) {
		this.ungroupedAmount = ungroupedAmount;
	}

	public BigDecimal getUngroupedShare() {
		return ungroupedShare;
	}

	public void setUngroupedShare(BigDecimal ungroupedShare) {
		this.ungroupedShare = ungroupedShare;
	}

	public int getPendingReview() {
		return pendingReview;
	}

	public void setPendingReview(int pendingReview) {
		this.pendingReview = pendingReview;
	}

	public int getRowsRead() {
		return rowsRead;
	}

	public void setRowsRead(int rowsRead) {
		this.rowsRead = rowsRead;
	}

	public List<LifeMonthDto> getMonths() {
		return months;
	}

	public void setMonths(List<LifeMonthDto> months) {
		this.months = months;
	}

	public List<LifeGroupDto> getGroups() {
		return groups;
	}

	public void setGroups(List<LifeGroupDto> groups) {
		this.groups = groups;
	}

	public List<LifeFindingDto> getFindings() {
		return findings;
	}

	public void setFindings(List<LifeFindingDto> findings) {
		this.findings = findings;
	}

	public LifePlanDto getPlan() {
		return plan;
	}

	public void setPlan(LifePlanDto plan) {
		this.plan = plan;
	}
}
