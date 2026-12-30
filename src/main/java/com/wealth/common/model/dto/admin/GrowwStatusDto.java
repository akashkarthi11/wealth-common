package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.sql.Timestamp;

// The signed-in user's own Groww connection. providerOn: an admin has switched Groww on in Common. tokenSet: an access token is saved (never the token). apiKeySet, totpSet: those details are saved;
// autoSignIn: both are saved, so the server signs in by itself each day. status is "ok" or "failed" from the last test or fetch, null when never tried. fetchAt and fetchNote: the last holdings fetch and its result.
public class GrowwStatusDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean providerOn;
	private boolean tokenSet;
	private boolean apiKeySet;
	private boolean totpSet;
	private boolean autoSignIn;
	private String status;
	private Timestamp checkedAt;
	private Timestamp fetchAt;
	private String fetchNote;

	public boolean isProviderOn() {
		return providerOn;
	}

	public void setProviderOn(boolean providerOn) {
		this.providerOn = providerOn;
	}

	public boolean isTokenSet() {
		return tokenSet;
	}

	public void setTokenSet(boolean tokenSet) {
		this.tokenSet = tokenSet;
	}

	public boolean isApiKeySet() {
		return apiKeySet;
	}

	public void setApiKeySet(boolean apiKeySet) {
		this.apiKeySet = apiKeySet;
	}

	public boolean isTotpSet() {
		return totpSet;
	}

	public void setTotpSet(boolean totpSet) {
		this.totpSet = totpSet;
	}

	public boolean isAutoSignIn() {
		return autoSignIn;
	}

	public void setAutoSignIn(boolean autoSignIn) {
		this.autoSignIn = autoSignIn;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getCheckedAt() {
		return checkedAt;
	}

	public void setCheckedAt(Timestamp checkedAt) {
		this.checkedAt = checkedAt;
	}

	public Timestamp getFetchAt() {
		return fetchAt;
	}

	public void setFetchAt(Timestamp fetchAt) {
		this.fetchAt = fetchAt;
	}

	public String getFetchNote() {
		return fetchNote;
	}

	public void setFetchNote(String fetchNote) {
		this.fetchNote = fetchNote;
	}
}
