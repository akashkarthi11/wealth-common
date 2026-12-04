package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The settings of the standby database copy job, kept in Settings > Environment. cron: the six-field Spring cron the job runs on (IST). customised: differs from the deployed default.
public class DatabaseCopyJobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String cron;
	private boolean customised;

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
