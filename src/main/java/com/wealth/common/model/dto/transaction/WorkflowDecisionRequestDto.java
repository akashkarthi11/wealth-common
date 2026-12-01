package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// decision: merge (it is the same payment as the candidate: nothing is added), accept (it is a real new transaction: it is added) or dismiss (ignore it for good).
// accountId: on accept, the user's account the line goes to when the reader could not place it (optional; it must be theirs).
public class WorkflowDecisionRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String decision;
	private String accountId;

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}
}
