package com.wealth.common.model.dto.discover2;

import java.io.Serializable;

// What one of the research roles found for a share: its score out of 10 (null when it had no figures), the finding and the concern.
public class Discover2NoteDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String role;
	private String label;
	private boolean available;
	private Integer score;
	private String finding;
	private String concern;

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	public String getFinding() {
		return finding;
	}

	public void setFinding(String finding) {
		this.finding = finding;
	}

	public String getConcern() {
		return concern;
	}

	public void setConcern(String concern) {
		this.concern = concern;
	}
}
