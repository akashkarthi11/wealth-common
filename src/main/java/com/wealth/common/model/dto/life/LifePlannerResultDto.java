package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The planner's answer, all by rule: what to save a month (in today's money), when it is reached, the ladder figures, four checks and, for retirement, other stop-working ages.
public class LifePlannerResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String error;
	private String goal;
	private Double need;
	private double monthly;
	private int months;
	private double target;
	private double targetFuture;
	private double have;
	private double left;
	private double guide;
	private String verdict;
	private Integer reachMonths;
	private String reachOn;
	private Double debtInterest;
	private int cushionMonths;
	private double cushionAmount;
	private double bankGap;
	private int bankGapMonths;
	private double realGrowth;
	private double growthUsed;
	private Double lowMonthShare;
	private boolean retiringSoon;
	private Integer lastsMonths;
	private Integer lastsToAge;
	private double spendAfterPension;
	private double shareSaved;
	private Double bankMonths;
	private Double cardUse;
	private double emiShare;
	private boolean metShare;
	private boolean metBank;
	private boolean metCard;
	private boolean metEmi;
	private List<LifePlannerAltDto> alternatives = new ArrayList<>();

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getGoal() {
		return goal;
	}

	public void setGoal(String goal) {
		this.goal = goal;
	}

	public Double getNeed() {
		return need;
	}

	public void setNeed(Double need) {
		this.need = need;
	}

	public double getMonthly() {
		return monthly;
	}

	public void setMonthly(double monthly) {
		this.monthly = monthly;
	}

	public int getMonths() {
		return months;
	}

	public void setMonths(int months) {
		this.months = months;
	}

	public double getTarget() {
		return target;
	}

	public void setTarget(double target) {
		this.target = target;
	}

	public double getTargetFuture() {
		return targetFuture;
	}

	public void setTargetFuture(double targetFuture) {
		this.targetFuture = targetFuture;
	}

	public double getHave() {
		return have;
	}

	public void setHave(double have) {
		this.have = have;
	}

	public double getLeft() {
		return left;
	}

	public void setLeft(double left) {
		this.left = left;
	}

	public double getGuide() {
		return guide;
	}

	public void setGuide(double guide) {
		this.guide = guide;
	}

	public String getVerdict() {
		return verdict;
	}

	public void setVerdict(String verdict) {
		this.verdict = verdict;
	}

	public Integer getReachMonths() {
		return reachMonths;
	}

	public void setReachMonths(Integer reachMonths) {
		this.reachMonths = reachMonths;
	}

	public String getReachOn() {
		return reachOn;
	}

	public void setReachOn(String reachOn) {
		this.reachOn = reachOn;
	}

	public Double getDebtInterest() {
		return debtInterest;
	}

	public void setDebtInterest(Double debtInterest) {
		this.debtInterest = debtInterest;
	}

	public int getCushionMonths() {
		return cushionMonths;
	}

	public void setCushionMonths(int cushionMonths) {
		this.cushionMonths = cushionMonths;
	}

	public double getCushionAmount() {
		return cushionAmount;
	}

	public void setCushionAmount(double cushionAmount) {
		this.cushionAmount = cushionAmount;
	}

	public double getBankGap() {
		return bankGap;
	}

	public void setBankGap(double bankGap) {
		this.bankGap = bankGap;
	}

	public int getBankGapMonths() {
		return bankGapMonths;
	}

	public void setBankGapMonths(int bankGapMonths) {
		this.bankGapMonths = bankGapMonths;
	}

	public double getRealGrowth() {
		return realGrowth;
	}

	public void setRealGrowth(double realGrowth) {
		this.realGrowth = realGrowth;
	}

	public double getGrowthUsed() {
		return growthUsed;
	}

	public void setGrowthUsed(double growthUsed) {
		this.growthUsed = growthUsed;
	}

	public Double getLowMonthShare() {
		return lowMonthShare;
	}

	public void setLowMonthShare(Double lowMonthShare) {
		this.lowMonthShare = lowMonthShare;
	}

	public boolean isRetiringSoon() {
		return retiringSoon;
	}

	public void setRetiringSoon(boolean retiringSoon) {
		this.retiringSoon = retiringSoon;
	}

	public Integer getLastsMonths() {
		return lastsMonths;
	}

	public void setLastsMonths(Integer lastsMonths) {
		this.lastsMonths = lastsMonths;
	}

	public Integer getLastsToAge() {
		return lastsToAge;
	}

	public void setLastsToAge(Integer lastsToAge) {
		this.lastsToAge = lastsToAge;
	}

	public double getSpendAfterPension() {
		return spendAfterPension;
	}

	public void setSpendAfterPension(double spendAfterPension) {
		this.spendAfterPension = spendAfterPension;
	}

	public double getShareSaved() {
		return shareSaved;
	}

	public void setShareSaved(double shareSaved) {
		this.shareSaved = shareSaved;
	}

	public Double getBankMonths() {
		return bankMonths;
	}

	public void setBankMonths(Double bankMonths) {
		this.bankMonths = bankMonths;
	}

	public Double getCardUse() {
		return cardUse;
	}

	public void setCardUse(Double cardUse) {
		this.cardUse = cardUse;
	}

	public double getEmiShare() {
		return emiShare;
	}

	public void setEmiShare(double emiShare) {
		this.emiShare = emiShare;
	}

	public boolean isMetShare() {
		return metShare;
	}

	public void setMetShare(boolean metShare) {
		this.metShare = metShare;
	}

	public boolean isMetBank() {
		return metBank;
	}

	public void setMetBank(boolean metBank) {
		this.metBank = metBank;
	}

	public boolean isMetCard() {
		return metCard;
	}

	public void setMetCard(boolean metCard) {
		this.metCard = metCard;
	}

	public boolean isMetEmi() {
		return metEmi;
	}

	public void setMetEmi(boolean metEmi) {
		this.metEmi = metEmi;
	}

	public List<LifePlannerAltDto> getAlternatives() {
		return alternatives;
	}

	public void setAlternatives(List<LifePlannerAltDto> alternatives) {
		this.alternatives = alternatives;
	}
}
