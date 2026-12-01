package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// Asks the AI agent about one open line of the Review tab: is it the same payment as one of its candidates? id: the open line's id (it must be the signed-in user's).
public class WorkflowJudgeRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
}
