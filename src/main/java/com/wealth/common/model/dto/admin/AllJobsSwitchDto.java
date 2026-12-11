package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// The overall jobs switch in Settings > Environment. enabled false: no job starts anything; each job keeps its own on/off state for when it is switched on again.
public class AllJobsSwitchDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean enabled;

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
}
