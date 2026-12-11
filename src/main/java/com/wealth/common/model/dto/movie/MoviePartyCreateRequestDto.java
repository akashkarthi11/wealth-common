package com.wealth.common.model.dto.movie;

import java.io.Serializable;
import java.util.List;

// Starts a party: the ready movie and up to 3 people from the user list.
public class MoviePartyCreateRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String movieId;
	private List<String> userIds;

	public String getMovieId() {
		return movieId;
	}

	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}

	public List<String> getUserIds() {
		return userIds;
	}

	public void setUserIds(List<String> userIds) {
		this.userIds = userIds;
	}
}
