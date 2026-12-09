package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.math.BigDecimal;

// One step of a saved plan: the finding it answers (its title and amount are copied from that finding, never from the AI), what to do and why in the AI's words.
public class LifeStepDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String findingId;
	private String title;
	private String action;
	private String why;
	private BigDecimal amount;

	public String getFindingId() {
		return findingId;
	}

	public void setFindingId(String findingId) {
		this.findingId = findingId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getWhy() {
		return why;
	}

	public void setWhy(String why) {
		this.why = why;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
}
