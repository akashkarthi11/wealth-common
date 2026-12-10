package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

// What a bond pays and when: the terms the payout calendar is worked out from. Dates are YYYY-MM-DD.
public class BondTermsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	// 12 characters, like INE00XL07015; may be empty.
	private String isin;
	private String issuer;
	// Of one bond, in the account's currency.
	private BigDecimal faceValue;
	// The yearly interest rate in percent (9.75), not the yield.
	private BigDecimal couponPercent;
	// fixed, floating or zero.
	private String couponType;
	// monthly, quarterly, half_yearly, yearly or on_maturity.
	private String payoutFrequency;
	// The day of the month the interest is paid (1 to 31); empty: the dates are counted back from the maturity date.
	private Integer payoutDay;
	// actual_actual (a period with a 29 February counts a 366-day year) or actual_365.
	private String dayCount;
	private String issueDate;
	private String maturityDate;
	// at_maturity or in_parts.
	private String repayment;
	private Boolean secured;
	// senior, subordinated or empty.
	private String seniority;
	private String rating;
	private String ratingAgency;
	// The parts of the principal when repayment is in_parts; empty otherwise.
	private List<BondPartDto> parts = new ArrayList<>();
	// The pages the terms were read from.
	private List<String> sourceUrls = new ArrayList<>();
	// When the owner last saved these terms; null until then.
	private Timestamp confirmedAt;

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getIssuer() {
		return issuer;
	}

	public void setIssuer(String issuer) {
		this.issuer = issuer;
	}

	public BigDecimal getFaceValue() {
		return faceValue;
	}

	public void setFaceValue(BigDecimal faceValue) {
		this.faceValue = faceValue;
	}

	public BigDecimal getCouponPercent() {
		return couponPercent;
	}

	public void setCouponPercent(BigDecimal couponPercent) {
		this.couponPercent = couponPercent;
	}

	public String getCouponType() {
		return couponType;
	}

	public void setCouponType(String couponType) {
		this.couponType = couponType;
	}

	public String getPayoutFrequency() {
		return payoutFrequency;
	}

	public void setPayoutFrequency(String payoutFrequency) {
		this.payoutFrequency = payoutFrequency;
	}

	public String getDayCount() {
		return dayCount;
	}

	public void setDayCount(String dayCount) {
		this.dayCount = dayCount;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getMaturityDate() {
		return maturityDate;
	}

	public void setMaturityDate(String maturityDate) {
		this.maturityDate = maturityDate;
	}

	public String getRepayment() {
		return repayment;
	}

	public void setRepayment(String repayment) {
		this.repayment = repayment;
	}

	public Boolean getSecured() {
		return secured;
	}

	public void setSecured(Boolean secured) {
		this.secured = secured;
	}

	public String getSeniority() {
		return seniority;
	}

	public void setSeniority(String seniority) {
		this.seniority = seniority;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public String getRatingAgency() {
		return ratingAgency;
	}

	public void setRatingAgency(String ratingAgency) {
		this.ratingAgency = ratingAgency;
	}

	public Integer getPayoutDay() {
		return payoutDay;
	}

	public void setPayoutDay(Integer payoutDay) {
		this.payoutDay = payoutDay;
	}

	public List<BondPartDto> getParts() {
		return parts;
	}

	public void setParts(List<BondPartDto> parts) {
		this.parts = parts;
	}

	public List<String> getSourceUrls() {
		return sourceUrls;
	}

	public void setSourceUrls(List<String> sourceUrls) {
		this.sourceUrls = sourceUrls;
	}

	public Timestamp getConfirmedAt() {
		return confirmedAt;
	}

	public void setConfirmedAt(Timestamp confirmedAt) {
		this.confirmedAt = confirmedAt;
	}
}
