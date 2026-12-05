package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// One service address: what is used now, what the deployment set, and whether the live check answers UP.
public class ConnectionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	// Kafka only: after this many seconds a cached read counts as stale and is refreshed (5 to 60).
	private int refreshSeconds;

	private String url;
	private String defaultUrl;
	private boolean customised;
	private String status;
	// The user the service signs in as (empty when none), and whether a password is set. The password itself is never returned.
	private String username;
	private boolean passwordSet;
	// The Active / Inactive switch (Redis and Kafka). Inactive means the BSS does not use the service; status is then OFF.
	private boolean enabled = true;

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDefaultUrl() {
		return defaultUrl;
	}

	public void setDefaultUrl(String defaultUrl) {
		this.defaultUrl = defaultUrl;
	}

	public boolean isCustomised() {
		return customised;
	}

	public void setCustomised(boolean customised) {
		this.customised = customised;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public boolean isPasswordSet() {
		return passwordSet;
	}

	public void setPasswordSet(boolean passwordSet) {
		this.passwordSet = passwordSet;
	}

	// The Postgres standby answer only: the second standby's address, login, status (UP, DOWN, NOT_CONFIGURED) and whether the BSS serves from it now. secondUrl is blank when there is none.
	private String secondUrl;
	private String secondUsername;
	private String secondStatus;
	private boolean secondServing;
	// The Redis answer only: whether the second Redis is switched on.
	private boolean secondEnabled = true;

	public String getSecondUrl() {
		return secondUrl;
	}

	public void setSecondUrl(String secondUrl) {
		this.secondUrl = secondUrl;
	}

	public String getSecondUsername() {
		return secondUsername;
	}

	public void setSecondUsername(String secondUsername) {
		this.secondUsername = secondUsername;
	}

	public String getSecondStatus() {
		return secondStatus;
	}

	public void setSecondStatus(String secondStatus) {
		this.secondStatus = secondStatus;
	}

	public boolean isSecondServing() {
		return secondServing;
	}

	public void setSecondServing(boolean secondServing) {
		this.secondServing = secondServing;
	}

	public boolean isSecondEnabled() {
		return secondEnabled;
	}

	public void setSecondEnabled(boolean secondEnabled) {
		this.secondEnabled = secondEnabled;
	}

	public int getRefreshSeconds() {
		return refreshSeconds;
	}

	public void setRefreshSeconds(int refreshSeconds) {
		this.refreshSeconds = refreshSeconds;
	}
}
