package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// Saves one extra Kafka cluster. A null or empty password keeps the one saved now. mechanism: SCRAM-SHA-256, SCRAM-SHA-512 or PLAIN. caPath is optional.
public class KafkaClusterRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private String servers;
	private String mechanism;
	private String username;
	private String password;
	private String caPath;
	private Boolean enabled;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getServers() {
		return servers;
	}

	public void setServers(String servers) {
		this.servers = servers;
	}

	public String getMechanism() {
		return mechanism;
	}

	public void setMechanism(String mechanism) {
		this.mechanism = mechanism;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCaPath() {
		return caPath;
	}

	public void setCaPath(String caPath) {
		this.caPath = caPath;
	}

	public Boolean getEnabled() {
		return enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}
}
