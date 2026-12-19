package com.wealth.common.model.dto.tax;

import java.io.Serializable;

// Which tax year to show: the year it starts in (2026 = 1 Apr 2026 to 31 Mar 2027).
public class TaxRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int taxYear;

	public int getTaxYear() {
		return taxYear;
	}

	public void setTaxYear(int taxYear) {
		this.taxYear = taxYear;
	}
}
