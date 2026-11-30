package com.wealth.common.model.dto.interest;

import java.io.Serializable;
import java.math.BigDecimal;

// What a save did, and a preview of what the nightly job will work out for the account (nothing is written by the preview).
public class InterestAccountResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String accountId;
	private String productKey;
	private boolean created;
	private String rateFrom;
	private BigDecimal ratePercent;
	private BigDecimal previousPercent;
	private String previewStatus;
	private int previewRows;
	private BigDecimal previewTotal;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getProductKey() {
		return productKey;
	}

	public void setProductKey(String productKey) {
		this.productKey = productKey;
	}

	public boolean isCreated() {
		return created;
	}

	public void setCreated(boolean created) {
		this.created = created;
	}

	public String getRateFrom() {
		return rateFrom;
	}

	public void setRateFrom(String rateFrom) {
		this.rateFrom = rateFrom;
	}

	public BigDecimal getRatePercent() {
		return ratePercent;
	}

	public void setRatePercent(BigDecimal ratePercent) {
		this.ratePercent = ratePercent;
	}

	public BigDecimal getPreviousPercent() {
		return previousPercent;
	}

	public void setPreviousPercent(BigDecimal previousPercent) {
		this.previousPercent = previousPercent;
	}

	public String getPreviewStatus() {
		return previewStatus;
	}

	public void setPreviewStatus(String previewStatus) {
		this.previewStatus = previewStatus;
	}

	public int getPreviewRows() {
		return previewRows;
	}

	public void setPreviewRows(int previewRows) {
		this.previewRows = previewRows;
	}

	public BigDecimal getPreviewTotal() {
		return previewTotal;
	}

	public void setPreviewTotal(BigDecimal previewTotal) {
		this.previewTotal = previewTotal;
	}
}
