package com.wealth.common.model.dto.life;

import java.io.Serializable;

// One thing the AI noticed in the payments themselves (a repeated payment, a single large one, a payee that belongs in another group): a short title and the detail in the AI's words.
public class LifeInsightDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String title;
	private String detail;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}
}
