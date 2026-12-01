package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The settings of the news research job, kept in Settings > Environment. enabled: the job is on. intervalHours: how often it runs (1 to 24). customised: differs from the deployed defaults.
// lastRunAt (ISO time) and lastNote: how the last run ended, read only (empty before the first run since the BSS started).
public class ResearchJobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean enabled;
	private int intervalHours;
	private boolean customised;
	private String lastRunAt;
	private String lastNote;

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public int getIntervalHours() {
		return intervalHours;
	}

	public void setIntervalHours(int intervalHours) {
		this.intervalHours = intervalHours;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}

	public String getLastRunAt() {
		return lastRunAt;
	}

	public void setLastRunAt(String lastRunAt) {
		this.lastRunAt = lastRunAt;
	}

	public String getLastNote() {
		return lastNote;
	}

	public void setLastNote(String lastNote) {
		this.lastNote = lastNote;
	}
}
