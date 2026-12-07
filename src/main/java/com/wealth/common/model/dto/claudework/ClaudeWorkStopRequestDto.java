package com.wealth.common.model.dto.claudework;

import java.io.Serializable;

// Settings > Claude work > Stop: the id of the waiting or running item to stop.
public class ClaudeWorkStopRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
}
