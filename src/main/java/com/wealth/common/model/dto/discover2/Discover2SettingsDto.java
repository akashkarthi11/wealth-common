package com.wealth.common.model.dto.discover2;

import java.io.Serializable;

// AI Discover 2's setting on the Environment screen: how many shares the scan researches, the range allowed and the deployed default.
public class Discover2SettingsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int shortlistSize;
	private int minShortlistSize;
	private int maxShortlistSize;
	private int defaultShortlistSize;
	private boolean customised;

	public int getShortlistSize() {
		return shortlistSize;
	}

	public void setShortlistSize(int shortlistSize) {
		this.shortlistSize = shortlistSize;
	}

	public int getMinShortlistSize() {
		return minShortlistSize;
	}

	public void setMinShortlistSize(int minShortlistSize) {
		this.minShortlistSize = minShortlistSize;
	}

	public int getMaxShortlistSize() {
		return maxShortlistSize;
	}

	public void setMaxShortlistSize(int maxShortlistSize) {
		this.maxShortlistSize = maxShortlistSize;
	}

	public int getDefaultShortlistSize() {
		return defaultShortlistSize;
	}

	public void setDefaultShortlistSize(int defaultShortlistSize) {
		this.defaultShortlistSize = defaultShortlistSize;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}
}
