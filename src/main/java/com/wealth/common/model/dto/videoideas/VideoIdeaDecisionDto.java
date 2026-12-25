package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// The owner's decision on one idea: approve, reject, reopen (back to proposed) or plan (move an approved idea to plannedOn, yyyy-MM-dd).
public class VideoIdeaDecisionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String decision;
	private String plannedOn;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getDecision() { return decision; }
	public void setDecision(String decision) { this.decision = decision; }
	public String getPlannedOn() { return plannedOn; }
	public void setPlannedOn(String plannedOn) { this.plannedOn = plannedOn; }
}
