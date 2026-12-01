package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.sql.Timestamp;

// The signed-in user's own Zerodha (Kite Connect) connection. providerOn: an admin has switched Zerodha on in Common. apiKeySet and secretSet: saved (never the values). signedIn: today's sign-in is still good (Zerodha ends it at 6 in the morning). loginUrl: where the user signs in at Zerodha, null until the api key is saved. status is ok or failed from the last sign-in or fetch.
public class ZerodhaStatusDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean providerOn;
	private boolean apiKeySet;
	private boolean secretSet;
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
}
