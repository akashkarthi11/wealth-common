package com.wealth.common.model.dto.passkey;

import java.io.Serializable;

// The browser's answer to a passkey ceremony (credential is the JSON of the credential); label names a new passkey.
public class PasskeyFinishRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String origin;
	private String challengeId;
	private String credential;
	private String label;

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getChallengeId() {
		return challengeId;
	}

	public void setChallengeId(String challengeId) {
		this.challengeId = challengeId;
	}

	public String getCredential() {
		return credential;
	}

	public void setCredential(String credential) {
		this.credential = credential;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}
}
