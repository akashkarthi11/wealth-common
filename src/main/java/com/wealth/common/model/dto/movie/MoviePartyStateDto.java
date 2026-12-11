package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// The live state every viewer follows: playing or paused at positionSec as of serverTimeMs; version rises with every host action; viewers counts who is connected.
public class MoviePartyStateDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String partyId;
	private String movieId;
	private String status;
	private boolean playing;
	private double positionSec;
	private long serverTimeMs;
	private long version;
	private int viewers;
	private Boolean host;

	public String getPartyId() {
		return partyId;
	}

	public void setPartyId(String partyId) {
		this.partyId = partyId;
	}

	public String getMovieId() {
		return movieId;
	}

	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean getPlaying() {
		return playing;
	}

	public void setPlaying(boolean playing) {
		this.playing = playing;
	}

	public double getPositionSec() {
		return positionSec;
	}

	public void setPositionSec(double positionSec) {
		this.positionSec = positionSec;
	}

	public long getServerTimeMs() {
		return serverTimeMs;
	}

	public void setServerTimeMs(long serverTimeMs) {
		this.serverTimeMs = serverTimeMs;
	}

	public long getVersion() {
		return version;
	}

	public void setVersion(long version) {
		this.version = version;
	}

	public int getViewers() {
		return viewers;
	}

	public void setViewers(int viewers) {
		this.viewers = viewers;
	}

	public Boolean getHost() {
		return host;
	}

	public void setHost(Boolean host) {
		this.host = host;
	}
}
