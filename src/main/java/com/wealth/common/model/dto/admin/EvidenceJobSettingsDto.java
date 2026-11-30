package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The settings of the daily stock evidence job, kept in Settings > Environment. enabled: the job is on. runHour and runMinute: the time it starts each weekday, IST (after the market's close).
// customised: differs from the deployed defaults. lastRunAt (ISO time) and lastNote: how the last run ended, read only (empty before the first run since the BSS started).
public class EvidenceJobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean enabled;
	private int runHour;
	private int runMinute;
	private boolean customised;
	private String lastRunAt;
	private String lastNote;

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public int getRunHour() {
		return runHour;
	}

	public void setRunHour(int runHour) {
		this.runHour = runHour;
	}

	public int getRunMinute() {
		return runMinute;
	}

	public void setRunMinute(int runMinute) {
		this.runMinute = runMinute;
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
