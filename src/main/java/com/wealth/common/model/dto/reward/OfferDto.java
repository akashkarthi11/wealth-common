package com.wealth.common.model.dto.reward;

import java.io.Serializable;
import java.math.BigDecimal;

// One card offer as shown on the Rewards screen. merchants and weekdays are comma separated (weekdays 0 = Sunday).
public class OfferDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String accountId;
	private String accountLabel;
	private String title;
	private String merchants;
	private String paymentMode;
	private String weekdays;
	private String benefitType;
	private BigDecimal benefitValue;
	private BigDecimal blockAmount;
	private BigDecimal maxBenefit;
	private BigDecimal minSpend;
	private BigDecimal maxSpend;
	private String rewardUnit;
	private String frequency;
	private Integer maxUses;
	private String period;
	private Integer cycleDay;
	private Integer periodMaxUses;
	private BigDecimal periodMaxBenefit;
	private String validFrom;
	private String validTo;
	private boolean active;
	private String verifyStatus;
	private String applyMode;
	private String exclusiveGroup;
	private String notes;
	private int uses;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getAccountLabel() {
		return accountLabel;
	}

	public void setAccountLabel(String accountLabel) {
		this.accountLabel = accountLabel;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMerchants() {
		return merchants;
	}

	public void setMerchants(String merchants) {
		this.merchants = merchants;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getWeekdays() {
		return weekdays;
	}

	public void setWeekdays(String weekdays) {
		this.weekdays = weekdays;
	}

	public String getBenefitType() {
		return benefitType;
	}

	public void setBenefitType(String benefitType) {
		this.benefitType = benefitType;
	}

	public BigDecimal getBenefitValue() {
		return benefitValue;
	}

	public void setBenefitValue(BigDecimal benefitValue) {
		this.benefitValue = benefitValue;
	}

	public BigDecimal getBlockAmount() {
		return blockAmount;
	}

	public void setBlockAmount(BigDecimal blockAmount) {
		this.blockAmount = blockAmount;
	}

	public BigDecimal getMaxBenefit() {
		return maxBenefit;
	}

	public void setMaxBenefit(BigDecimal maxBenefit) {
		this.maxBenefit = maxBenefit;
	}

	public BigDecimal getMinSpend() {
		return minSpend;
	}

	public void setMinSpend(BigDecimal minSpend) {
		this.minSpend = minSpend;
	}

	public BigDecimal getMaxSpend() {
		return maxSpend;
	}

	public void setMaxSpend(BigDecimal maxSpend) {
		this.maxSpend = maxSpend;
	}

	public String getRewardUnit() {
		return rewardUnit;
	}

	public void setRewardUnit(String rewardUnit) {
		this.rewardUnit = rewardUnit;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public Integer getMaxUses() {
		return maxUses;
	}

	public void setMaxUses(Integer maxUses) {
		this.maxUses = maxUses;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public Integer getCycleDay() {
		return cycleDay;
	}

	public void setCycleDay(Integer cycleDay) {
		this.cycleDay = cycleDay;
	}

	public Integer getPeriodMaxUses() {
		return periodMaxUses;
	}

	public void setPeriodMaxUses(Integer periodMaxUses) {
		this.periodMaxUses = periodMaxUses;
	}

	public BigDecimal getPeriodMaxBenefit() {
		return periodMaxBenefit;
	}

	public void setPeriodMaxBenefit(BigDecimal periodMaxBenefit) {
		this.periodMaxBenefit = periodMaxBenefit;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getVerifyStatus() {
		return verifyStatus;
	}

	public void setVerifyStatus(String verifyStatus) {
		this.verifyStatus = verifyStatus;
	}

	public String getApplyMode() {
		return applyMode;
	}

	public void setApplyMode(String applyMode) {
		this.applyMode = applyMode;
	}

	public String getExclusiveGroup() {
		return exclusiveGroup;
	}

	public void setExclusiveGroup(String exclusiveGroup) {
		this.exclusiveGroup = exclusiveGroup;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public int getUses() {
		return uses;
	}

	public void setUses(int uses) {
		this.uses = uses;
	}
}
