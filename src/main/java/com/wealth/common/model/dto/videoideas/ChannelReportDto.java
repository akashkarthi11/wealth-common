package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The numbers of the whole YouTube channel or of the blog. source: youtube or blog. items = public videos or posts online; countedAt is a time with its offset (India time).
// late = the last count is more than a day old. Fields a source does not have are empty: likes, comments and subscribers on the blog, the Google figures on YouTube.
public class ChannelReportDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String source;
	private String countedAt;
	private boolean late;
	private int items;
	private long views;
	private long views7;
	private Long likes;
	private Long comments;
	private Long subscribers;
	private Long googleClicks;
	private Long googleShown;
	// The views each counted day added, oldest first; the first count has no day before it and is left out.
	private List<ChannelCountDto> days = new ArrayList<>();
	private List<ChannelCountDto> searches = new ArrayList<>();
	private List<ChannelCountDto> origins = new ArrayList<>();

	public String getSource() { return source; }
	public void setSource(String source) { this.source = source; }
	public String getCountedAt() { return countedAt; }
	public void setCountedAt(String countedAt) { this.countedAt = countedAt; }
	public boolean isLate() { return late; }
	public void setLate(boolean late) { this.late = late; }
	public int getItems() { return items; }
	public void setItems(int items) { this.items = items; }
	public long getViews() { return views; }
	public void setViews(long views) { this.views = views; }
	public long getViews7() { return views7; }
	public void setViews7(long views7) { this.views7 = views7; }
	public Long getLikes() { return likes; }
	public void setLikes(Long likes) { this.likes = likes; }
	public Long getComments() { return comments; }
	public void setComments(Long comments) { this.comments = comments; }
	public Long getSubscribers() { return subscribers; }
	public void setSubscribers(Long subscribers) { this.subscribers = subscribers; }
	public Long getGoogleClicks() { return googleClicks; }
	public void setGoogleClicks(Long googleClicks) { this.googleClicks = googleClicks; }
	public Long getGoogleShown() { return googleShown; }
	public void setGoogleShown(Long googleShown) { this.googleShown = googleShown; }
	public List<ChannelCountDto> getDays() { return days; }
	public void setDays(List<ChannelCountDto> days) { this.days = days == null ? new ArrayList<>() : days; }
	public List<ChannelCountDto> getSearches() { return searches; }
	public void setSearches(List<ChannelCountDto> searches) { this.searches = searches == null ? new ArrayList<>() : searches; }
	public List<ChannelCountDto> getOrigins() { return origins; }
	public void setOrigins(List<ChannelCountDto> origins) { this.origins = origins == null ? new ArrayList<>() : origins; }
}
