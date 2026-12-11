package com.wealth.common.model.dto.discover2;

import java.io.Serializable;

// The new shortlist size for AI Discover 2 (5 to 100).
public class Discover2SettingsRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int shortlistSize;

	public int getShortlistSize() {
		return shortlistSize;
	}

	public void setShortlistSize(int shortlistSize) {
		this.shortlistSize = shortlistSize;
	}
}
