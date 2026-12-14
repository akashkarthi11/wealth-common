package com.wealth.common.model.dto.movie;

import java.io.Serializable;
import java.util.List;

// An open watch party: its movie, the host, the allow-list and whether the caller is the host.
public class MoviePartyDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String movieId;
	private String movieTitle;
	private String youtubeId;
	private String hostId;
	private String hostName;
	private String status;
	private Boolean host;
	private List<MoviePartyMemberDto> members;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getMovieId() {
		return movieId;
	}

	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}

	public String getMovieTitle() {
		return movieTitle;
	}

	public void setMovieTitle(String movieTitle) {
		this.movieTitle = movieTitle;
	}

	public String getHostId() {
		return hostId;
	}

	public void setHostId(String hostId) {
		this.hostId = hostId;
	}

	public String getHostName() {
		return hostName;
	}

	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Boolean getHost() {
		return host;
	}

	public void setHost(Boolean host) {
		this.host = host;
	}

	public List<MoviePartyMemberDto> getMembers() {
		return members;
	}

	public void setMembers(List<MoviePartyMemberDto> members) {
		this.members = members;
	}

	// The YouTube video id when this video plays from YouTube instead of a file; empty otherwise.
	public String getYoutubeId() {
		return youtubeId;
	}

	public void setYoutubeId(String youtubeId) {
		this.youtubeId = youtubeId;
	}
}
