package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Chooses the cluster for one purpose; main or empty means the deployed Kafka.
public class KafkaPurposeRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String purpose;
	private String cluster;

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getCluster() {
		return cluster;
	}

	public void setCluster(String cluster) {
		this.cluster = cluster;
	}
}
