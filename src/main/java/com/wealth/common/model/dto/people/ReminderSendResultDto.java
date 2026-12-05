package com.wealth.common.model.dto.people;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// configured is false when no email sender is set on the server (nothing is sent then).
public class ReminderSendResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean configured;
	private int sent;
	// SMS: how many reminders were queued for the phone (0 or 1 for one person).
	private int queued;
	private List<ReminderOutcomeDto> outcomes = new ArrayList<>();

	public boolean isConfigured() {
		return configured;
	}

	public void setConfigured(boolean configured) {
		this.configured = configured;
	}

	public int getSent() {
		return sent;
	}

	public void setSent(int sent) {
		this.sent = sent;
	}

	public int getQueued() {
		return queued;
	}

	public void setQueued(int queued) {
		this.queued = queued;
	}

	public List<ReminderOutcomeDto> getOutcomes() {
		return outcomes;
	}

	public void setOutcomes(List<ReminderOutcomeDto> outcomes) {
		this.outcomes = outcomes;
	}
}
