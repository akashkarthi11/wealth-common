package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// The Tax screen for one tax year: income found, what the user entered, both regimes, and what is still to pay.
public class TaxSummaryDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int taxYear;
	private String label;
	private String fromDay;
	private String toDay;
	private List<Integer> years = new ArrayList<>();
	private List<TaxIncomeLineDto> incomeLines = new ArrayList<>();
	private TaxInputsDto inputs;
	private TaxRegimeDto newRegime;
	private TaxRegimeDto oldRegime;
	private String betterRegime;
	private BigDecimal taxPaid;
	private boolean salaryEstimate;
	private boolean ratesVerified;
	private BigDecimal unsortedAmount;
	private int unsortedCount;
	private List<TaxAdvanceDto> advance = new ArrayList<>();
	private TaxInvestmentsDto investments;

	public int getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(int taxYear) {
		this.taxYear = taxYear;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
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

	public List<Integer> getYears() {
		return years;
	}

	public void setYears(List<Integer> years) {
		this.years = years;
	}

	public List<TaxIncomeLineDto> getIncomeLines() {
		return incomeLines;
	}

	public void setIncomeLines(List<TaxIncomeLineDto> incomeLines) {
		this.incomeLines = incomeLines;
	}

	public TaxInputsDto getInputs() {
		return inputs;
	}

	public void setInputs(TaxInputsDto inputs) {
		this.inputs = inputs;
	}

	public TaxRegimeDto getNewRegime() {
		return newRegime;
	}

	public void setNewRegime(TaxRegimeDto newRegime) {
		this.newRegime = newRegime;
	}

	public TaxRegimeDto getOldRegime() {
		return oldRegime;
	}

	public void setOldRegime(TaxRegimeDto oldRegime) {
		this.oldRegime = oldRegime;
	}

	public String getBetterRegime() {
		return betterRegime;
	}

	public void setBetterRegime(String betterRegime) {
		this.betterRegime = betterRegime;
	}

	public BigDecimal getTaxPaid() {
		return taxPaid;
	}

	public void setTaxPaid(BigDecimal taxPaid) {
		this.taxPaid = taxPaid;
	}

	public boolean isSalaryEstimate() {
		return salaryEstimate;
	}

	public void setSalaryEstimate(boolean salaryEstimate) {
		this.salaryEstimate = salaryEstimate;
	}

	public boolean isRatesVerified() {
		return ratesVerified;
	}

	public void setRatesVerified(boolean ratesVerified) {
		this.ratesVerified = ratesVerified;
	}

	public BigDecimal getUnsortedAmount() {
		return unsortedAmount;
	}

	public void setUnsortedAmount(BigDecimal unsortedAmount) {
		this.unsortedAmount = unsortedAmount;
	}

	public int getUnsortedCount() {
		return unsortedCount;
	}

	public void setUnsortedCount(int unsortedCount) {
		this.unsortedCount = unsortedCount;
	}

	public List<TaxAdvanceDto> getAdvance() {
		return advance;
	}

	public void setAdvance(List<TaxAdvanceDto> advance) {
		this.advance = advance;
	}

	public TaxInvestmentsDto getInvestments() {
		return investments;
	}

	public void setInvestments(TaxInvestmentsDto investments) {
		this.investments = investments;
	}
}
