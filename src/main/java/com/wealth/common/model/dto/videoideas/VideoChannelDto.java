package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// One YouTube channel of a user and what the app keeps for it. languages: codes, the first is the language of the sound.
// searchWords: the words whose YouTube searches are read (empty = the AI agent's own list). Days are weekdays, 1 = Monday to 7 = Sunday; times are HH:mm in India.
// Only in the list of channels: ideasToDecide, and the next planned video (nextVideoOn yyyy-MM-dd, nextVideoAt HH:mm; empty when none is planned).
// The YouTube sign-in the app keeps for the channel is never sent, only its state: youtubeSignin "ok" or "ended" (null = none kept),
// youtubeRights (upload, manage, numbers), and when it was saved and last checked (yyyy-MM-ddTHH:mm in India).
// The blog: blogOn (a post for each video), the chosen blog (blogId, blogUrl, blogName) and its sign-in state like YouTube's (blogSignin, blogSigninAt, blogCheckedAt).
public class VideoChannelDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String title;
	private String youtubeChannelId;
	private String topic;
	private String descriptionLine;
	private String longTime;
	private String shortTime;
	private boolean active;
	// The channel's videos are animated cartoons; the AI then also gets the cartoon guide.
	private boolean cartoon;
	private List<String> languages = new ArrayList<>();
	private List<String> searchWords = new ArrayList<>();
	// The countries whose people the videos are for, as two letters (IN, US, GB, CA, AU), the main one first. Empty in a save = keep what is stored.
	private List<String> countries = new ArrayList<>();
	private List<Integer> longDays = new ArrayList<>();
	private List<Integer> shortDays = new ArrayList<>();
	private Integer ideasToDecide;
	private String nextVideoOn;
	private String nextVideoAt;
	private String youtubeSignin;
	private String youtubeSigninAt;
	private String youtubeCheckedAt;
	private List<String> youtubeRights = new ArrayList<>();
	private boolean blogOn;
	private String blogId;
	private String blogUrl;
	private String blogName;
	private String blogSignin;
	private String blogSigninAt;
	private String blogCheckedAt;
	// true = the owner's laptop writes this channel's blog posts, so the switch stays off here.
	private boolean blogLaptop;
	// The blog's SEO, done by the app: the topics a post may carry (empty = any), whether the blog sign-in also reaches Google Search,
	// and what the last run found (null = no run yet).
	private List<String> blogTopics = new ArrayList<>();
	private boolean blogSearch;
	private ChannelBlogSeoDto blogSeo;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getYoutubeChannelId() { return youtubeChannelId; }
	public void setYoutubeChannelId(String youtubeChannelId) { this.youtubeChannelId = youtubeChannelId; }
	public String getTopic() { return topic; }
	public void setTopic(String topic) { this.topic = topic; }
	public String getDescriptionLine() { return descriptionLine; }
	public void setDescriptionLine(String descriptionLine) { this.descriptionLine = descriptionLine; }
	public String getLongTime() { return longTime; }
	public void setLongTime(String longTime) { this.longTime = longTime; }
	public String getShortTime() { return shortTime; }
	public void setShortTime(String shortTime) { this.shortTime = shortTime; }
	public boolean isActive() { return active; }
	public boolean isCartoon() { return cartoon; }
	public void setCartoon(boolean cartoon) { this.cartoon = cartoon; }
	public void setActive(boolean active) { this.active = active; }
	public List<String> getLanguages() { return languages; }
	public void setLanguages(List<String> languages) { this.languages = languages == null ? new ArrayList<>() : languages; }
	public List<String> getSearchWords() { return searchWords; }
	public void setSearchWords(List<String> searchWords) { this.searchWords = searchWords == null ? new ArrayList<>() : searchWords; }
	public List<String> getCountries() { return countries; }
	public void setCountries(List<String> countries) { this.countries = countries == null ? new ArrayList<>() : countries; }
	public List<Integer> getLongDays() { return longDays; }
	public void setLongDays(List<Integer> longDays) { this.longDays = longDays == null ? new ArrayList<>() : longDays; }
	public List<Integer> getShortDays() { return shortDays; }
	public void setShortDays(List<Integer> shortDays) { this.shortDays = shortDays == null ? new ArrayList<>() : shortDays; }
	public Integer getIdeasToDecide() { return ideasToDecide; }
	public void setIdeasToDecide(Integer ideasToDecide) { this.ideasToDecide = ideasToDecide; }
	public String getNextVideoOn() { return nextVideoOn; }
	public void setNextVideoOn(String nextVideoOn) { this.nextVideoOn = nextVideoOn; }
	public String getNextVideoAt() { return nextVideoAt; }
	public void setNextVideoAt(String nextVideoAt) { this.nextVideoAt = nextVideoAt; }
	public String getYoutubeSignin() { return youtubeSignin; }
	public void setYoutubeSignin(String youtubeSignin) { this.youtubeSignin = youtubeSignin; }
	public String getYoutubeSigninAt() { return youtubeSigninAt; }
	public void setYoutubeSigninAt(String youtubeSigninAt) { this.youtubeSigninAt = youtubeSigninAt; }
	public String getYoutubeCheckedAt() { return youtubeCheckedAt; }
	public void setYoutubeCheckedAt(String youtubeCheckedAt) { this.youtubeCheckedAt = youtubeCheckedAt; }
	public List<String> getYoutubeRights() { return youtubeRights; }
	public void setYoutubeRights(List<String> youtubeRights) { this.youtubeRights = youtubeRights == null ? new ArrayList<>() : youtubeRights; }
	public boolean isBlogOn() { return blogOn; }
	public void setBlogOn(boolean blogOn) { this.blogOn = blogOn; }
	public String getBlogId() { return blogId; }
	public void setBlogId(String blogId) { this.blogId = blogId; }
	public String getBlogUrl() { return blogUrl; }
	public void setBlogUrl(String blogUrl) { this.blogUrl = blogUrl; }
	public String getBlogName() { return blogName; }
	public void setBlogName(String blogName) { this.blogName = blogName; }
	public String getBlogSignin() { return blogSignin; }
	public void setBlogSignin(String blogSignin) { this.blogSignin = blogSignin; }
	public String getBlogSigninAt() { return blogSigninAt; }
	public void setBlogSigninAt(String blogSigninAt) { this.blogSigninAt = blogSigninAt; }
	public String getBlogCheckedAt() { return blogCheckedAt; }
	public void setBlogCheckedAt(String blogCheckedAt) { this.blogCheckedAt = blogCheckedAt; }
	public boolean isBlogLaptop() { return blogLaptop; }
	public void setBlogLaptop(boolean blogLaptop) { this.blogLaptop = blogLaptop; }
	public List<String> getBlogTopics() { return blogTopics; }
	public void setBlogTopics(List<String> blogTopics) { this.blogTopics = blogTopics == null ? new ArrayList<>() : blogTopics; }
	public boolean isBlogSearch() { return blogSearch; }
	public void setBlogSearch(boolean blogSearch) { this.blogSearch = blogSearch; }
	public ChannelBlogSeoDto getBlogSeo() { return blogSeo; }
	public void setBlogSeo(ChannelBlogSeoDto blogSeo) { this.blogSeo = blogSeo; }
}
