package com.wealth.common.model.dto.tax;

import java.io.Serializable;
import java.math.BigDecimal;

// What the app cannot see for one tax year, typed by the user. A box left empty is null. All amounts are in rupees for the whole year.
public class TaxInputsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int taxYear;
	private BigDecimal grossSalary;
	private BigDecimal tdsSalary;
	private BigDecimal professionalTax;
	private BigDecimal hraExemption;
	private BigDecimal tdsOther;
	private BigDecimal advanceTaxPaid;
	private BigDecimal deduction80c;
	private BigDecimal deduction80d;
	private BigDecimal deduction80ccd1b;
	private BigDecimal homeLoanInterest;
	private BigDecimal deductionOther;
	private BigDecimal stcgEquity;
	private BigDecimal ltcgEquity;
	private BigDecimal stcgOther;
	private BigDecimal ltcgOther;

	public int getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(int taxYear) {
		this.taxYear = taxYear;
	}

	public BigDecimal getGrossSalary() {
		return grossSalary;
	}

	public void setGrossSalary(BigDecimal grossSalary) {
		this.grossSalary = grossSalary;
	}

	public BigDecimal getTdsSalary() {
		return tdsSalary;
	}

	public void setTdsSalary(BigDecimal tdsSalary) {
		this.tdsSalary = tdsSalary;
	}

	public BigDecimal getProfessionalTax() {
		return professionalTax;
	}

	public void setProfessionalTax(BigDecimal professionalTax) {
		this.professionalTax = professionalTax;
	}

	public BigDecimal getHraExemption() {
		return hraExemption;
	}

	public void setHraExemption(BigDecimal hraExemption) {
		this.hraExemption = hraExemption;
	}

	public BigDecimal getTdsOther() {
		return tdsOther;
	}

	public void setTdsOther(BigDecimal tdsOther) {
		this.tdsOther = tdsOther;
	}

	public BigDecimal getAdvanceTaxPaid() {
		return advanceTaxPaid;
	}

	public void setAdvanceTaxPaid(BigDecimal advanceTaxPaid) {
		this.advanceTaxPaid = advanceTaxPaid;
	}

	public BigDecimal getDeduction80c() {
		return deduction80c;
	}

	public void setDeduction80c(BigDecimal deduction80c) {
		this.deduction80c = deduction80c;
	}

	public BigDecimal getDeduction80d() {
		return deduction80d;
	}

	public void setDeduction80d(BigDecimal deduction80d) {
		this.deduction80d = deduction80d;
	}

	public BigDecimal getDeduction80ccd1b() {
		return deduction80ccd1b;
	}

	public void setDeduction80ccd1b(BigDecimal deduction80ccd1b) {
		this.deduction80ccd1b = deduction80ccd1b;
	}

	public BigDecimal getHomeLoanInterest() {
		return homeLoanInterest;
	}

	public void setHomeLoanInterest(BigDecimal homeLoanInterest) {
		this.homeLoanInterest = homeLoanInterest;
	}

	public BigDecimal getDeductionOther() {
		return deductionOther;
	}

	public void setDeductionOther(BigDecimal deductionOther) {
		this.deductionOther = deductionOther;
	}

	public BigDecimal getStcgEquity() {
		return stcgEquity;
	}

	public void setStcgEquity(BigDecimal stcgEquity) {
		this.stcgEquity = stcgEquity;
	}

	public BigDecimal getLtcgEquity() {
		return ltcgEquity;
	}

	public void setLtcgEquity(BigDecimal ltcgEquity) {
		this.ltcgEquity = ltcgEquity;
	}

	public BigDecimal getStcgOther() {
		return stcgOther;
	}

	public void setStcgOther(BigDecimal stcgOther) {
		this.stcgOther = stcgOther;
	}

	public BigDecimal getLtcgOther() {
		return ltcgOther;
	}

	public void setLtcgOther(BigDecimal ltcgOther) {
		this.ltcgOther = ltcgOther;
	}
}
