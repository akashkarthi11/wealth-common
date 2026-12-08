package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// One "Free memory now" run: the memory figures just before and just after the full garbage collection, and how long it took.
public class JvmCompactDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private JvmStatusDto before;
	private JvmStatusDto after;
	private long tookMs;

	public JvmStatusDto getBefore() {
		return before;
	}

	public void setBefore(JvmStatusDto before) {
		this.before = before;
	}

	public JvmStatusDto getAfter() {
		return after;
	}

	public void setAfter(JvmStatusDto after) {
		this.after = after;
	}

	public long getTookMs() {
		return tookMs;
	}

	public void setTookMs(long tookMs) {
		this.tookMs = tookMs;
	}
}
