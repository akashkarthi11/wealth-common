package com.wealth.common.model.dto.passkey;

import java.io.Serializable;

// The browser's options for a passkey ceremony, as the JSON the browser needs, and the id to send back with the answer.
public class PasskeyStartDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String challengeId;
	private String options;

	public String getChallengeId() {
		return challengeId;
	}

	public void setChallengeId(String challengeId) {
		this.challengeId = challengeId;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}
}
