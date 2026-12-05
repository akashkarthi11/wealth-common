package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// One extra Kafka cluster as the Environment screen shows it. The password is never returned; status is UP, DOWN, OFF or NOT_CONFIGURED.
public class KafkaClusterDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private String servers;
	private String mechanism;
	private String username;
	private boolean passwordSet;
	private String caPath;
	private boolean enabled;
	private String status;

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

	public boolean isPasswordSet() {
		return passwordSet;
	}

	public void setPasswordSet(boolean passwordSet) {
		this.passwordSet = passwordSet;
	}

	public String getCaPath() {
		return caPath;
	}

	public void setCaPath(String caPath) {
		this.caPath = caPath;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
