package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// One point the daily SEO look found in an online blog post that needs new text: the post and what is wrong.
public class ChannelBlogFixDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String title;
	private String url;
	private String point;

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public String getPoint() { return point; }
	public void setPoint(String point) { this.point = point; }
}
