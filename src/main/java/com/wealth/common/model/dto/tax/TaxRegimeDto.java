package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;

// The tax of one regime, line by line, in rupees.
public class TaxRegimeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String regime;
	private BigDecimal grossIncome;
	private BigDecimal standardDeduction;
	private BigDecimal exemptions;
	private BigDecimal deductions;
	private BigDecimal taxableIncome;
	private BigDecimal slabTax;
	private BigDecimal rebate;
	private BigDecimal gainsTax;
	private BigDecimal surcharge;
	private BigDecimal cess;
	private BigDecimal totalTax;
	private BigDecimal payable;

	public String getRegime() {
		return regime;
	}

	public void setRegime(String regime) {
		this.regime = regime;
	}

	public BigDecimal getGrossIncome() {
		return grossIncome;
	}

	public void setGrossIncome(BigDecimal grossIncome) {
		this.grossIncome = grossIncome;
	}

	public BigDecimal getStandardDeduction() {
		return standardDeduction;
	}

	public void setStandardDeduction(BigDecimal standardDeduction) {
		this.standardDeduction = standardDeduction;
	}

	public BigDecimal getExemptions() {
		return exemptions;
	}

	public void setExemptions(BigDecimal exemptions) {
		this.exemptions = exemptions;
	}

	public BigDecimal getDeductions() {
		return deductions;
	}

	public void setDeductions(BigDecimal deductions) {
		this.deductions = deductions;
	}

	public BigDecimal getTaxableIncome() {
		return taxableIncome;
	}

	public void setTaxableIncome(BigDecimal taxableIncome) {
		this.taxableIncome = taxableIncome;
	}

	public BigDecimal getSlabTax() {
		return slabTax;
	}

	public void setSlabTax(BigDecimal slabTax) {
		this.slabTax = slabTax;
	}

	public BigDecimal getRebate() {
		return rebate;
	}

	public void setRebate(BigDecimal rebate) {
		this.rebate = rebate;
	}

	public BigDecimal getGainsTax() {
		return gainsTax;
	}

	public void setGainsTax(BigDecimal gainsTax) {
		this.gainsTax = gainsTax;
	}

	public BigDecimal getSurcharge() {
		return surcharge;
	}

	public void setSurcharge(BigDecimal surcharge) {
		this.surcharge = surcharge;
	}

	public BigDecimal getCess() {
		return cess;
	}

	public void setCess(BigDecimal cess) {
		this.cess = cess;
	}

	public BigDecimal getTotalTax() {
		return totalTax;
	}

	public void setTotalTax(BigDecimal totalTax) {
		this.totalTax = totalTax;
	}

	public BigDecimal getPayable() {
		return payable;
	}

	public void setPayable(BigDecimal payable) {
		this.payable = payable;
	}
}
