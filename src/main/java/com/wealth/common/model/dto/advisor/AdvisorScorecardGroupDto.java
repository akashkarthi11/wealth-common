package com.wealth.common.model.dto.advisor;

import java.io.Serializable;

// One row of a scorecard breakdown (by decision, or by how many steps the debate had): label is the group ("BUY", "HOLD", "SELL", or a step count such as "27"); judged is how many calls in
// this group have a real outcome (not pending or invalid); correct is how many of those matched the stock's own move.
public class AdvisorScorecardGroupDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String label;
	private int judged;
	private int correct;

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public int getJudged() {
		return judged;
	}

	public void setJudged(int judged) {
		this.judged = judged;
	}

	public int getCorrect() {
		return correct;
	}

	public void setCorrect(int correct) {
		this.correct = correct;
	}
}
