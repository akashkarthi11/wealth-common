package com.wealth.common.model.dto.movie;

import java.io.Serializable;
import java.util.List;

// The open parties the caller hosts or was invited to; for an admin also the ready movies and the people who can be invited.
public class MoviePartyListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<MoviePartyDto> parties;
	private List<MovieDto> movies;
	private List<MoviePartyMemberDto> invitable;

	public List<MoviePartyDto> getParties() {
		return parties;
	}

	public void setParties(List<MoviePartyDto> parties) {
		this.parties = parties;
	}

	public List<MovieDto> getMovies() {
		return movies;
	}

	public void setMovies(List<MovieDto> movies) {
		this.movies = movies;
	}

	public List<MoviePartyMemberDto> getInvitable() {
		return invitable;
	}

	public void setInvitable(List<MoviePartyMemberDto> invitable) {
		this.invitable = invitable;
	}
}
