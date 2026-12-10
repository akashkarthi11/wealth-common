package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.sql.Timestamp;

// The signed-in user's own Upstox connection. providerOn: an admin has switched Upstox on in Common. apiKeySet, secretSet: saved (never the values). redirectUri: the registered redirect address (not a secret). signedIn: today's sign-in is still good (Upstox ends it at 3:30 in the morning). loginUrl: where the user signs in at Upstox, null until the api key and the redirect address are saved. status is ok or failed from the last sign-in or fetch.
public class UpstoxStatusDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean providerOn;
	private boolean apiKeySet;
	private boolean secretSet;
	private boolean pinSet;
	private boolean totpSet;
	private boolean autoSignIn;
	private String redirectUri;
	private boolean signedIn;
	private String loginUrl;
	private String status;
	private Timestamp checkedAt;
	private String fetchNote;
	private Timestamp fetchAt;

	public boolean isProviderOn() {
		return providerOn;
	}

	public void setProviderOn(boolean providerOn) {
		this.providerOn = providerOn;
	}

	public boolean isApiKeySet() {
		return apiKeySet;
	}

	public void setApiKeySet(boolean apiKeySet) {
		this.apiKeySet = apiKeySet;
	}

	public String getRedirectUri() {
		return redirectUri;
	}

	public void setRedirectUri(String redirectUri) {
		this.redirectUri = redirectUri;
	}

	public boolean isSecretSet() {
		return secretSet;
	}

	public void setSecretSet(boolean secretSet) {
		this.secretSet = secretSet;
	}

	public boolean isSignedIn() {
		return signedIn;
	}

	public void setSignedIn(boolean signedIn) {
		this.signedIn = signedIn;
	}

	public String getLoginUrl() {
		return loginUrl;
	}

	public void setLoginUrl(String loginUrl) {
		this.loginUrl = loginUrl;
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

	public String getFetchNote() {
		return fetchNote;
	}

	public void setFetchNote(String fetchNote) {
		this.fetchNote = fetchNote;
	}

	public Timestamp getFetchAt() {
		return fetchAt;
	}

	public void setFetchAt(Timestamp fetchAt) {
		this.fetchAt = fetchAt;
	}

	public boolean isPinSet() {
		return pinSet;
	}

	public void setPinSet(boolean pinSet) {
		this.pinSet = pinSet;
	}

	public boolean isTotpSet() {
		return totpSet;
	}

	public void setTotpSet(boolean totpSet) {
		this.totpSet = totpSet;
	}

	// The key, the PIN and the TOTP secret are saved and Upstox has not refused them: the server signs in by itself each day.
	public boolean isAutoSignIn() {
		return autoSignIn;
	}

	public void setAutoSignIn(boolean autoSignIn) {
		this.autoSignIn = autoSignIn;
	}
}
