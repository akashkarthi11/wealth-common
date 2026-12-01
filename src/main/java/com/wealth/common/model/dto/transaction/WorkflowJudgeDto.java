package com.wealth.common.model.dto.transaction;

import java.io.Serializable;

// The AI agent's suggestion for one open line of the Review tab. verdict: same, different or unsure. candidateId: the stored transaction it is the same payment as (only with "same").
// reason: one plain sentence. confidence: 0 to 100 or null. note: why there is no suggestion (the agent is off or busy); the other fields are then empty. The user still decides.
public class WorkflowJudgeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String verdict;
	private String candidateId;
	private String reason;
	private Integer confidence;
	private String note;

	public String getVerdict() {
		return verdict;
	}

	public void setVerdict(String verdict) {
		this.verdict = verdict;
	}

	public String getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(String candidateId) {
		this.candidateId = candidateId;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Integer getConfidence() {
		return confidence;
	}

	public void setConfidence(Integer confidence) {
		this.confidence = confidence;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}
