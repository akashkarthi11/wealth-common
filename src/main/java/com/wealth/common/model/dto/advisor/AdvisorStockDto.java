package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

// One stock the user holds with its newest Stock Advisor run: status (queued, running, completed, failed, partially_completed or null when never run), step = steps done of totalSteps, the decision (BUY, HOLD, SELL or DATA REQUIRED) and the summary once completed, running = the server is advancing it now.
public class AdvisorStockDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String company;
	private String runId;
	private String status;
	private int step;
	private int totalSteps;
	private Timestamp runAt;
	private String decision;
	private String summary;
	private String lastError;
	private boolean running;
	// the CIO's own confidence (0-100) and biggest risk for this decision; null until the run has a completed report, and null for a report saved before this field existed.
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

	public Timestamp getRunAt() {
		return runAt;
	}

	public void setRunAt(Timestamp runAt) {
		this.runAt = runAt;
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
