package com.wealth.common.model.dto.aichat;

import java.io.Serializable;
import java.util.List;

// AI chat: the new question and the last few messages of the conversation, oldest first.
public class AiChatRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String prompt;
	private List<Turn> history;

	public String getPrompt() {
		return prompt;
	}

	public void setPrompt(String prompt) {
		this.prompt = prompt;
	}

	public List<Turn> getHistory() {
		return history;
	}

	public void setHistory(List<Turn> history) {
		this.history = history;
	}

	// One earlier message: role is user or assistant.
	public static class Turn implements Serializable {

		private static final long serialVersionUID = 1L;

		private String role;
		private String text;

		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}

		public String getText() {
			return text;
		}

		public void setText(String text) {
			this.text = text;
		}
	}
}
