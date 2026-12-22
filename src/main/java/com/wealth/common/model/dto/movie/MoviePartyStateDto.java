package com.wealth.common.model.dto.movie;

import java.io.Serializable;
import java.util.List;

// The live state every viewer follows: playing or paused at positionSec as of serverTimeMs; version rises with every play, pause or seek; viewers counts who is connected; me, peers and signals carry the voice set-up (signals are handed over once, on the state call); source is the host's choice for everyone (direct or site), empty until the host picks one.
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
	private String me;
	private List<String> peers;
	private List<MoviePartySignalDto> signals;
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

	public String getMe() {
		return me;
	}

	public void setMe(String me) {
		this.me = me;
	}

	public List<String> getPeers() {
		return peers;
	}

	public void setPeers(List<String> peers) {
		this.peers = peers;
	}

	public List<MoviePartySignalDto> getSignals() {
		return signals;
	}

	public void setSignals(List<MoviePartySignalDto> signals) {
		this.signals = signals;
	}
}
