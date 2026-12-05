package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The extra Kafka clusters and the purpose table shown on the Environment screen.
public class KafkaClustersDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<KafkaClusterDto> clusters = new ArrayList<>();
	private List<KafkaPurposeDto> purposes = new ArrayList<>();

	public List<KafkaClusterDto> getClusters() {
		return clusters;
	}

	public void setClusters(List<KafkaClusterDto> clusters) {
		this.clusters = clusters;
	}

	public List<KafkaPurposeDto> getPurposes() {
		return purposes;
	}

	public void setPurposes(List<KafkaPurposeDto> purposes) {
		this.purposes = purposes;
	}
}
