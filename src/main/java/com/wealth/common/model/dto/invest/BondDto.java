package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// One bond holding with its terms and payout calendar. terms is null for a bond saved before its terms were entered.
public class BondDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String instrumentId;
	private String name;
	private String symbol;
	private BigDecimal quantity;
	private String boughtOn;
	private BondTermsDto terms;
	// Oldest first.
	private List<BondPayoutDto> payouts = new ArrayList<>();
	// The first expected payout from today on; empty when none is left.
	private String nextPayoutOn;
	private BigDecimal nextPayoutAmount;
	// False for a preview and for a save refused because of problems.
	private boolean saved;
	// What is missing or wrong in the terms, one sentence each; empty when they are fine.
	private List<String> problems = new ArrayList<>();

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getInstrumentId() {
		return instrumentId;
	}

	public void setInstrumentId(String instrumentId) {
		this.instrumentId = instrumentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public String getBoughtOn() {
		return boughtOn;
	}

	public void setBoughtOn(String boughtOn) {
		this.boughtOn = boughtOn;
	}

	public BondTermsDto getTerms() {
		return terms;
	}

	public void setTerms(BondTermsDto terms) {
		this.terms = terms;
	}

	public List<BondPayoutDto> getPayouts() {
		return payouts;
	}

	public void setPayouts(List<BondPayoutDto> payouts) {
		this.payouts = payouts;
	}

	public String getNextPayoutOn() {
		return nextPayoutOn;
	}

	public void setNextPayoutOn(String nextPayoutOn) {
		this.nextPayoutOn = nextPayoutOn;
	}

	public BigDecimal getNextPayoutAmount() {
		return nextPayoutAmount;
	}

	public void setNextPayoutAmount(BigDecimal nextPayoutAmount) {
		this.nextPayoutAmount = nextPayoutAmount;
	}

	public boolean isSaved() {
		return saved;
	}

	public void setSaved(boolean saved) {
		this.saved = saved;
	}

	public List<String> getProblems() {
		return problems;
	}

	public void setProblems(List<String> problems) {
		this.problems = problems;
	}
}
