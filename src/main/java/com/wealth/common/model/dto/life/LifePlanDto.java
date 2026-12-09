package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

// The plan the AI wrote from the findings: status is none (never asked), making, ready or failed; note says why there is no plan when there is none.
public class LifePlanDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String status;
	private Timestamp requestedAt;
	private Timestamp madeAt;
	private String model;
	private String summary;
	private String note;
	private List<LifeStepDto> steps = new ArrayList<>();
	private List<LifeInsightDto> insights = new ArrayList<>();

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getRequestedAt() {
		return requestedAt;
	}

	public void setRequestedAt(Timestamp requestedAt) {
		this.requestedAt = requestedAt;
	}

	public Timestamp getMadeAt() {
		return madeAt;
	}

	public void setMadeAt(Timestamp madeAt) {
		this.madeAt = madeAt;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public List<LifeStepDto> getSteps() {
		return steps;
	}

	public void setSteps(List<LifeStepDto> steps) {
		this.steps = steps;
	}

	public List<LifeInsightDto> getInsights() {
		return insights;
	}

	public void setInsights(List<LifeInsightDto> insights) {
		this.insights = insights;
	}
}
