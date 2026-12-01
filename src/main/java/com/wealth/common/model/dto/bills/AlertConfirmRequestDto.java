package com.wealth.common.model.dto.bills;

import java.io.Serializable;

// The user says this transaction paid this alert.
public class AlertConfirmRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String alertId;
	private String transactionId;

	public String getAlertId() {
		return alertId;
	}

	public void setAlertId(String alertId) {
		this.alertId = alertId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
}
