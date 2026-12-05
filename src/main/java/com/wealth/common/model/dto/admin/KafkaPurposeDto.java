package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// One Kafka purpose: the topic it uses, the cluster it is sent to (main or a saved name) and whether the BSS code uses it yet.
public class KafkaPurposeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String purpose;
	private String topic;
	private String cluster;
	private boolean wired;

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getTopic() {
		return topic;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public String getCluster() {
		return cluster;
	}

	public void setCluster(String cluster) {
		this.cluster = cluster;
	}

	public boolean isWired() {
		return wired;
	}

	public void setWired(boolean wired) {
		this.wired = wired;
	}
}
