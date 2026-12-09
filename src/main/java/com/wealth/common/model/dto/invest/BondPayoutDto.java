package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.math.BigDecimal;

// One payout date of a bond holding: what is expected and, once it arrives, what came. Dates are YYYY-MM-DD; amounts are before tax.
public class BondPayoutDto implements Serializable {

	private static final long serialVersionUID = 1L;

	// Empty in a preview: the row is not stored yet.
	private String id;
	private String dueOn;
	// interest or principal.
	private String kind;
	private BigDecimal expectedAmount;
	// expected, received or missed.
	private String status;
	private BigDecimal receivedAmount;
	private BigDecimal tdsAmount;
	private String receivedOn;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDueOn() {
		return dueOn;
	}

	public void setDueOn(String dueOn) {
		this.dueOn = dueOn;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public BigDecimal getExpectedAmount() {
		return expectedAmount;
	}

	public void setExpectedAmount(BigDecimal expectedAmount) {
		this.expectedAmount = expectedAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public BigDecimal getReceivedAmount() {
		return receivedAmount;
	}

	public void setReceivedAmount(BigDecimal receivedAmount) {
		this.receivedAmount = receivedAmount;
	}

	public BigDecimal getTdsAmount() {
		return tdsAmount;
	}

	public void setTdsAmount(BigDecimal tdsAmount) {
		this.tdsAmount = tdsAmount;
	}

	public String getReceivedOn() {
		return receivedOn;
	}

	public void setReceivedOn(String receivedOn) {
		this.receivedOn = receivedOn;
	}
}
