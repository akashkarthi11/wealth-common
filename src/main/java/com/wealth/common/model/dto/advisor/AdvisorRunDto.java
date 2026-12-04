package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.util.List;

// A run as the screen shows it: the same fields as a stock row, plus note = why nothing was started (for example the stock is not held, or the agent is off), or null.
public class AdvisorRunDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String company;
	private String runId;
	private String status;
	private int step;
	private int totalSteps;
	private String decision;
	private String summary;
	private String lastError;
	private boolean running;
	private String note;
	private List<AdvisorMessageDto> messages;
	private Integer confidence;
	private String biggestRisk;
	private List<AdvisorEvidenceTagDto> evidenceTags;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getRunId() {
		return runId;
	}

	public void setRunId(String runId) {
		this.runId = runId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getStep() {
		return step;
	}

	public void setStep(int step) {
		this.step = step;
	}

	public int getTotalSteps() {
		return totalSteps;
	}

	public void setTotalSteps(int totalSteps) {
		this.totalSteps = totalSteps;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getLastError() {
		return lastError;
	}

	public void setLastError(String lastError) {
		this.lastError = lastError;
	}

	public boolean isRunning() {
		return running;
	}

	public void setRunning(boolean running) {
		this.running = running;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public List<AdvisorMessageDto> getMessages() {
		return messages;
	}

	public void setMessages(List<AdvisorMessageDto> messages) {
		this.messages = messages;
	}

	public Integer getConfidence() {
		return confidence;
	}

	public void setConfidence(Integer confidence) {
		this.confidence = confidence;
	}

	public String getBiggestRisk() {
		return biggestRisk;
	}

	public void setBiggestRisk(String biggestRisk) {
		this.biggestRisk = biggestRisk;
	}

	public List<AdvisorEvidenceTagDto> getEvidenceTags() {
		return evidenceTags;
	}

	public void setEvidenceTags(List<AdvisorEvidenceTagDto> evidenceTags) {
		this.evidenceTags = evidenceTags;
	}
}
