package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// One uploaded video of a channel and its blog post. state: none (no post sent for a check), failed (points to repair), checked (passed, not sent) or sent.
// Times are yyyy-MM-ddTHH:mm in India: videoAt = the video's public time, onlineAt = the post's. online = the post's time has come.
public class ChannelBlogPostDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String title;
	private String state;
	private String url;
	private String videoAt;
	private String onlineAt;
	private boolean online;
	private boolean linkAdded;
	private int points;

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getState() { return state; }
	public void setState(String state) { this.state = state; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public String getVideoAt() { return videoAt; }
	public void setVideoAt(String videoAt) { this.videoAt = videoAt; }
	public String getOnlineAt() { return onlineAt; }
	public void setOnlineAt(String onlineAt) { this.onlineAt = onlineAt; }
	public boolean isOnline() { return online; }
	public void setOnline(boolean online) { this.online = online; }
	public boolean isLinkAdded() { return linkAdded; }
	public void setLinkAdded(boolean linkAdded) { this.linkAdded = linkAdded; }
	public int getPoints() { return points; }
	public void setPoints(int points) { this.points = points; }
}
