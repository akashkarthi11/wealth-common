package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// The host's control: action is play, pause, seek or source; positionSec is where the movie is, in seconds; source (direct or site) is read only for the source action.
public class MoviePartyControlRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String partyId;
	private String action;
	private double positionSec;
	private String source;

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getPartyId() {
		return partyId;
	}

	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public double getPositionSec() {
		return positionSec;
	}

	public void setPositionSec(double positionSec) {
		this.positionSec = positionSec;
	}
}
