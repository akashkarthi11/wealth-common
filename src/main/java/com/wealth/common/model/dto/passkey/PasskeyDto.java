package com.wealth.common.model.dto.passkey;

import java.io.Serializable;

// One passkey of the signed-in user. Times are ISO text.
public class PasskeyDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String label;
	private String createdAt;
	private String lastUsedAt;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getLastUsedAt() {
		return lastUsedAt;
	}

	public void setLastUsedAt(String lastUsedAt) {
		this.lastUsedAt = lastUsedAt;
	}
}
