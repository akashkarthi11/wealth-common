package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// Adds a movie from a link: the title shown in the list and the http or https address of an MP4 or WebM file.
public class MovieLinkRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String title;
	private String url;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}
}
