package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// A bond added or corrected by hand: the holding (asset class bond), the day it was bought and its terms. previewOnly works out the payout calendar and saves nothing.
public class BondSaveRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private HoldingSaveRequestDto holding;
	// YYYY-MM-DD; empty: today. Payouts are expected only after this day.
	private String boughtOn;
	private BondTermsDto terms;
	private boolean previewOnly;

	public HoldingSaveRequestDto getHolding() {
		return holding;
	}

	public void setHolding(HoldingSaveRequestDto holding) {
		this.holding = holding;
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

	public boolean isPreviewOnly() {
		return previewOnly;
	}

	public void setPreviewOnly(boolean previewOnly) {
		this.previewOnly = previewOnly;
	}
}
