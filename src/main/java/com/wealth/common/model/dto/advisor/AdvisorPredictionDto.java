package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

// One past Stock Advisor call: the decision (BUY, HOLD or SELL), when it was made, the stock's price then, how many days later it is judged (horizonDays), and how many steps that debate had.
// judged is false while the horizon has not passed yet or its evaluation is still pending; outcome, observedPrice, stockReturnPct and evaluatedAt stay null until then. correct compares the
// decision with the stock's own move (no index price is stored): BUY is right when the stock clearly rose, SELL when it clearly fell, HOLD when it stayed close to flat.
public class AdvisorPredictionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ticker;
	private String company;
	private String action;
	private Timestamp asOf;
	private BigDecimal referencePrice;
	private int horizonDays;
	private int totalSteps;
	private String outcome;
	private BigDecimal observedPrice;
	private BigDecimal stockReturnPct;
	private Timestamp evaluatedAt;
	private boolean judged;
	private boolean correct;

	public String getTicker() {
		return ticker;
	}

	public void setTicker(String ticker) {
		this.ticker = ticker;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Timestamp getAsOf() {
		return asOf;
	}

	public void setAsOf(Timestamp asOf) {
		this.asOf = asOf;
	}

	public BigDecimal getReferencePrice() {
		return referencePrice;
	}

	public void setReferencePrice(BigDecimal referencePrice) {
		this.referencePrice = referencePrice;
	}

	public int getHorizonDays() {
		return horizonDays;
	}

	public void setHorizonDays(int horizonDays) {
		this.horizonDays = horizonDays;
	}

	public int getTotalSteps() {
		return totalSteps;
	}

	public void setTotalSteps(int totalSteps) {
		this.totalSteps = totalSteps;
	}

	public String getOutcome() {
		return outcome;
	}

	public void setOutcome(String outcome) {
		this.outcome = outcome;
	}

	public BigDecimal getObservedPrice() {
		return observedPrice;
	}

	public void setObservedPrice(BigDecimal observedPrice) {
		this.observedPrice = observedPrice;
	}

	public BigDecimal getStockReturnPct() {
		return stockReturnPct;
	}

	public void setStockReturnPct(BigDecimal stockReturnPct) {
		this.stockReturnPct = stockReturnPct;
	}

	public Timestamp getEvaluatedAt() {
		return evaluatedAt;
	}

	public void setEvaluatedAt(Timestamp evaluatedAt) {
		this.evaluatedAt = evaluatedAt;
	}

	public boolean isJudged() {
		return judged;
	}

	public void setJudged(boolean judged) {
		this.judged = judged;
	}

	public boolean isCorrect() {
		return correct;
	}

	public void setCorrect(boolean correct) {
		this.correct = correct;
	}
}
