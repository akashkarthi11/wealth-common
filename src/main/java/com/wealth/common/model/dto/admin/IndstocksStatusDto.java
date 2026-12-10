package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.sql.Timestamp;

// The signed-in user's own INDstocks connection. providerOn: an admin has switched INDstocks on in Common. tokenSet: a token is saved (never the token). clientIdSet, mpinSet, totpSet: those details are saved; autoSignIn: all three are saved, so the server signs in by itself each day. fetchAt and fetchNote: the last holdings fetch and its result. status is "ok" or "failed" from the last test, null when never tested.
public class IndstocksStatusDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean providerOn;
	private boolean tokenSet;
	private boolean clientIdSet;
	private boolean mpinSet;
	private boolean totpSet;
	private boolean autoSignIn;
	private Timestamp fetchAt;
	private String fetchNote;
	private String status;
	private Timestamp checkedAt;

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

	public boolean isClientIdSet() {
		return clientIdSet;
	}

	public void setClientIdSet(boolean clientIdSet) {
		this.clientIdSet = clientIdSet;
	}

	public boolean isMpinSet() {
		return mpinSet;
	}

	public void setMpinSet(boolean mpinSet) {
		this.mpinSet = mpinSet;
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
}
