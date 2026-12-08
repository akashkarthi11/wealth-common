package com.wealth.common.model.dto.bills;

import java.io.Serializable;

// The user says this transaction paid this subscription's next payment.
public class SubscriptionLinkRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String transactionId;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
}
