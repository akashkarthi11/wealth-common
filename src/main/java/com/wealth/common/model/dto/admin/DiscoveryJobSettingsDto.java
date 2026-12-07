package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The AI Discover daily debate cap, kept in Settings > Environment. maxDebatesPerDay: at most this many debates a day, so the search does not use up the AI model the held shares also need.
// customised: differs from the deployed default.
public class DiscoveryJobSettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int maxDebatesPerDay;
	private boolean customised;

	public int getMaxDebatesPerDay() {
		return maxDebatesPerDay;
	}

	public void setMaxDebatesPerDay(int maxDebatesPerDay) {
		this.maxDebatesPerDay = maxDebatesPerDay;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}
}
