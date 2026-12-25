package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.List;

// How much a video idea is in demand now, as counted facts and the level worked out from them. level: high, medium or low; score is what it was worked out from.
// videoData = the YouTube figures are part of it (a YouTube key is set); without it the level comes from the news alone and the YouTube fields are empty.
public class VideoIdeaTrendDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String level;
	private int score;
	private boolean videoData;
	// News headlines of the last storyDays days that hold the idea's search words; null = could not be counted.
	private Integer stories;
	private int storyDays;
	// How many of today's top business stories hold the idea's search words.
	private int topStories;
	// A search trending on Google in India today that holds the idea's search words; empty = none.
	private String search;
	// Days to the money date the idea names; null = it names none.
	private Integer deadlineDays;
	// YouTube: videos on the topic published in the last 7 days and their views, videos of the last 30 days, and how many channels with 100,000 subscribers or more made one.
	private Integer videos7;
	private Long views7;
	private Integer videos30;
	private Integer bigChannels30;
	// The most watched video on the topic of the last 30 days.
	private String topVideoTitle;
	private String topVideoChannel;
	private String topVideoUrl;
	private Long topVideoViews;
	// The search phrases the counts were made with, kept so a count can be traced; null on a trend saved before they were kept.
	private List<String> keywords;

	public String getLevel() { return level; }
	public void setLevel(String level) { this.level = level; }
	public int getScore() { return score; }
	public void setScore(int score) { this.score = score; }
	public boolean isVideoData() { return videoData; }
	public void setVideoData(boolean videoData) { this.videoData = videoData; }
	public Integer getStories() { return stories; }
	public void setStories(Integer stories) { this.stories = stories; }
	public int getStoryDays() { return storyDays; }
	public void setStoryDays(int storyDays) { this.storyDays = storyDays; }
	public int getTopStories() { return topStories; }
	public void setTopStories(int topStories) { this.topStories = topStories; }
	public String getSearch() { return search; }
	public void setSearch(String search) { this.search = search; }
	public Integer getDeadlineDays() { return deadlineDays; }
	public void setDeadlineDays(Integer deadlineDays) { this.deadlineDays = deadlineDays; }
	public Integer getVideos7() { return videos7; }
	public void setVideos7(Integer videos7) { this.videos7 = videos7; }
	public Long getViews7() { return views7; }
	public void setViews7(Long views7) { this.views7 = views7; }
	public Integer getVideos30() { return videos30; }
	public void setVideos30(Integer videos30) { this.videos30 = videos30; }
	public Integer getBigChannels30() { return bigChannels30; }
	public void setBigChannels30(Integer bigChannels30) { this.bigChannels30 = bigChannels30; }
	public String getTopVideoTitle() { return topVideoTitle; }
	public void setTopVideoTitle(String topVideoTitle) { this.topVideoTitle = topVideoTitle; }
	public String getTopVideoChannel() { return topVideoChannel; }
	public void setTopVideoChannel(String topVideoChannel) { this.topVideoChannel = topVideoChannel; }
	public String getTopVideoUrl() { return topVideoUrl; }
	public void setTopVideoUrl(String topVideoUrl) { this.topVideoUrl = topVideoUrl; }
	public Long getTopVideoViews() { return topVideoViews; }
	public void setTopVideoViews(Long topVideoViews) { this.topVideoViews = topVideoViews; }
	public List<String> getKeywords() { return keywords; }
	public void setKeywords(List<String> keywords) { this.keywords = keywords; }
}
