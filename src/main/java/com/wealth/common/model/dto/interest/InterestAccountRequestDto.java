package com.wealth.common.model.dto.interest;

import java.io.Serializable;
import java.math.BigDecimal;

import com.wealth.common.model.dto.account.FdTermsDto;

// Set up or change the interest of one of the caller's accounts. A value left out keeps the saved one; the rate is a percent per year (6.5), a deposit sends its terms and, when paid out, the account it is paid into.
public class InterestAccountRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String creditFrequency;
	private String creditAnchor;
	private BigDecimal annualRatePercent;
	private Integer balanceMaxAgeDays;
	private Boolean paused;
	private String recordMode;
	private String effectiveFrom;
	private FdTermsDto fdTerms;
	private String payoutAccountId;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getCreditFrequency() {
		return creditFrequency;
	}

	public void setCreditFrequency(String creditFrequency) {
		this.creditFrequency = creditFrequency;
	}

	public String getCreditAnchor() {
		return creditAnchor;
	}

	public void setCreditAnchor(String creditAnchor) {
		this.creditAnchor = creditAnchor;
	}

	public BigDecimal getAnnualRatePercent() {
		return annualRatePercent;
	}

	public void setAnnualRatePercent(BigDecimal annualRatePercent) {
		this.annualRatePercent = annualRatePercent;
	}

	public Integer getBalanceMaxAgeDays() {
		return balanceMaxAgeDays;
	}

	public void setBalanceMaxAgeDays(Integer balanceMaxAgeDays) {
		this.balanceMaxAgeDays = balanceMaxAgeDays;
	}

	public Boolean getPaused() {
		return paused;
	}

	public void setPaused(Boolean paused) {
		this.paused = paused;
	}

	public String getRecordMode() {
		return recordMode;
	}

	public void setRecordMode(String recordMode) {
		this.recordMode = recordMode;
	}

	public String getEffectiveFrom() {
		return effectiveFrom;
	}

	public void setEffectiveFrom(String effectiveFrom) {
		this.effectiveFrom = effectiveFrom;
	}

	public FdTermsDto getFdTerms() {
		return fdTerms;
	}

	public void setFdTerms(FdTermsDto fdTerms) {
		this.fdTerms = fdTerms;
	}

	public String getPayoutAccountId() {
		return payoutAccountId;
	}

	public void setPayoutAccountId(String payoutAccountId) {
		this.payoutAccountId = payoutAccountId;
	}
}
