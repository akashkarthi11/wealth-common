package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.sql.Timestamp;

// What the planner screen opens with: the figures read from the user's own data, their saved answers (null when none) and the result for the saved answers.
public class LifePlannerDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private LifePlannerAnswersDto prefill;
	private LifePlannerAnswersDto saved;
	private LifePlannerResultDto result;
	private Timestamp savedAt;

	public LifePlannerAnswersDto getPrefill() {
		return prefill;
	}

	public void setPrefill(LifePlannerAnswersDto prefill) {
		this.prefill = prefill;
	}

	public LifePlannerAnswersDto getSaved() {
		return saved;
	}

	public void setSaved(LifePlannerAnswersDto saved) {
		this.saved = saved;
	}

	public LifePlannerResultDto getResult() {
		return result;
	}

	public void setResult(LifePlannerResultDto result) {
		this.result = result;
	}

	public Timestamp getSavedAt() {
		return savedAt;
	}

	public void setSavedAt(Timestamp savedAt) {
		this.savedAt = savedAt;
	}
}
