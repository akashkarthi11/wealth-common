package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.util.List;

// The settings of the timed Angel One fetch, kept in Settings > Environment. Sent by the admin to change them and returned as they are now.
// enabled: the job is on. defaultMinutes: the interval a user has until they pick one. minutes: the intervals a user may pick (from 1, 5, 10, 15, 30, 60).
// holidayRuns and holidayMinutes: identical holdings in this many runs over this many minutes pause a user for the day. customised: differs from the deployed defaults.
public class JobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean enabled;
	private int defaultMinutes;
	private List<Integer> minutes;
	private int holidayRuns;
	private int holidayMinutes;
	private boolean customised;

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

	public int getHolidayRuns() {
		return holidayRuns;
	}

	public void setHolidayRuns(int holidayRuns) {
		this.holidayRuns = holidayRuns;
	}

	public int getHolidayMinutes() {
		return holidayMinutes;
	}

	public void setHolidayMinutes(int holidayMinutes) {
		this.holidayMinutes = holidayMinutes;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}
}
