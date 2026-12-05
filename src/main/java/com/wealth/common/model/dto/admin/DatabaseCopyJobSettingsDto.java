package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The settings of the standby database copy job, kept in Settings > Environment. enabled: the job is on. cron: the six-field Spring cron the job runs on (IST). customised: differs from the deployed default.
public class DatabaseCopyJobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	// Defaults true so a row saved before this field existed (enabled absent from its JSON) still deserialises as on.
	private boolean enabled = true;
	private String cron;
	private boolean customised;
	// Where the copy goes: standby (the first standby), second (the second standby) or both. Absent in an older saved row, so it reads as both.
	private String target = "both";

	public String getTarget() {
		return target;
	}

	public void setTarget(String target) {
		this.target = target;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public String getCron() {
		return cron;
	}

	public void setCron(String cron) {
		this.cron = cron;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}
}
