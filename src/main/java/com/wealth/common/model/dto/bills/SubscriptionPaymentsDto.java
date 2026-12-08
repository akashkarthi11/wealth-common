package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Recent money out the user can pick from to say a subscription was paid.
public class SubscriptionPaymentsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<AlertCandidateDto> payments = new ArrayList<>();

	public List<AlertCandidateDto> getPayments() {
		return payments;
	}

	public void setPayments(List<AlertCandidateDto> payments) {
		this.payments = payments;
	}
}
