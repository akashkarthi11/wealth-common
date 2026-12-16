package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.util.List;

// The settings of the timed Gmail read, kept in Settings > Environment. enabled: the job is on. defaultMinutes: the interval a user has until they pick one.
// minutes: the intervals a user may pick (from 5, 15, 30, 60). These are for the bank alerts read; statementDefaultMinutes and statementMinutes are the same for the statements read
// (left out, they follow the alerts ones). customised: differs from the deployed defaults.
public class GmailJobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean enabled;
	private int defaultMinutes;
	private List<Integer> minutes;
	private Integer statementDefaultMinutes;
	private List<Integer> statementMinutes;
	private boolean customised;

	public Integer getStatementDefaultMinutes() {
		return statementDefaultMinutes;
	}

	public void setStatementDefaultMinutes(Integer statementDefaultMinutes) {
		this.statementDefaultMinutes = statementDefaultMinutes;
	}

	public List<Integer> getStatementMinutes() {
		return statementMinutes;
	}

	public void setStatementMinutes(List<Integer> statementMinutes) {
		this.statementMinutes = statementMinutes;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public int getDefaultMinutes() {
		return defaultMinutes;
	}

	public void setDefaultMinutes(int defaultMinutes) {
		this.defaultMinutes = defaultMinutes;
	}

	public List<Integer> getMinutes() {
		return minutes;
	}

	public void setMinutes(List<Integer> minutes) {
		this.minutes = minutes;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}
}
