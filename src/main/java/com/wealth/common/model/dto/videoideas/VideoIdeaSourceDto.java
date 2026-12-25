package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// What a video idea came from: a news headline (kind news, with its link) or a usual money date (kind date).
public class VideoIdeaSourceDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String kind;
	private String title;
	private String publisher;
	private String url;
	private String date;

	public String getKind() { return kind; }
	public void setKind(String kind) { this.kind = kind; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getPublisher() { return publisher; }
	public void setPublisher(String publisher) { this.publisher = publisher; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public String getDate() { return date; }
	public void setDate(String date) { this.date = date; }
}
