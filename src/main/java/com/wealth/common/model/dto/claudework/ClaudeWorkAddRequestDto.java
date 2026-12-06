package com.wealth.common.model.dto.claudework;

import java.io.Serializable;

// Settings > Claude work > Add work: the instruction an agent is to carry out.
public class ClaudeWorkAddRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String instruction;

	public String getInstruction() {
		return instruction;
	}

	public void setInstruction(String instruction) {
		this.instruction = instruction;
	}
}
