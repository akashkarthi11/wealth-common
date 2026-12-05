package com.wealth.common.model.dto.sms;

import java.io.Serializable;

// What the phone app reports about itself with each call: version, whether automatic sending runs (on / limited / off), the catch-up interval, the last SMS seen and the last catch-up.
public class SmsPhoneStatusDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String appVersion;
	private String autoSending;
	private Integer syncMinutes;
	private String lastSeen;
	private String lastSync;
	private String reportedAt;
	// Whether the app may send SMS (the permission is granted); null from an app build that does not say.
	private Boolean canSend;

	public String getAppVersion() {
		return appVersion;
	}

	public void setAppVersion(String appVersion) {
		this.appVersion = appVersion;
	}

	public String getAutoSending() {
		return autoSending;
	}

	public void setAutoSending(String autoSending) {
		this.autoSending = autoSending;
	}

	public Integer getSyncMinutes() {
		return syncMinutes;
	}

	public void setSyncMinutes(Integer syncMinutes) {
		this.syncMinutes = syncMinutes;
	}

	public String getLastSeen() {
		return lastSeen;
	}

	public void setLastSeen(String lastSeen) {
		this.lastSeen = lastSeen;
	}

	public String getLastSync() {
		return lastSync;
	}

	public void setLastSync(String lastSync) {
		this.lastSync = lastSync;
	}

	public Boolean getCanSend() {
		return canSend;
	}

	public void setCanSend(Boolean canSend) {
		this.canSend = canSend;
	}

	public String getReportedAt() {
		return reportedAt;
	}

	public void setReportedAt(String reportedAt) {
		this.reportedAt = reportedAt;
	}
}
