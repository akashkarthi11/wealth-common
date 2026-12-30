package com.wealth.common.model.dto.blog;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// One post of the Rupee Basics blog. onlineAt is a time with its offset (India time); online = that time has come. html is filled only when one post is opened.
// channelId and channelTitle: the channel whose blog the post is on.
public class BlogPostDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String slug;
	private String title;
	private List<String> labels = new ArrayList<>();
	private String url;
	private String videoId;
	private boolean videoTall;
	private boolean online;
	private String onlineAt;
	private String html;
	private String channelId;
	private String channelTitle;

	public String getSlug() { return slug; }
	public void setSlug(String slug) { this.slug = slug; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public List<String> getLabels() { return labels; }
	public void setLabels(List<String> labels) { this.labels = labels == null ? new ArrayList<>() : labels; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public String getVideoId() { return videoId; }
	public void setVideoId(String videoId) { this.videoId = videoId; }
	public boolean isVideoTall() { return videoTall; }
	public void setVideoTall(boolean videoTall) { this.videoTall = videoTall; }
	public boolean isOnline() { return online; }
	public void setOnline(boolean online) { this.online = online; }
	public String getOnlineAt() { return onlineAt; }
	public void setOnlineAt(String onlineAt) { this.onlineAt = onlineAt; }
	public String getHtml() { return html; }
	public void setHtml(String html) { this.html = html; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public String getChannelTitle() { return channelTitle; }
	public void setChannelTitle(String channelTitle) { this.channelTitle = channelTitle; }
}
