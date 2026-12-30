package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The Channels screen: the signed-in user's channels. After a save, savedId is the channel that was saved;
// a save that was not done leaves savedId empty and says why in note.
// Only in answers about a channel's blog: blogs (the blogs of the signed-in Google account, to choose from; null when they were not read) and blogPosts (the channel's videos with their posts).
public class VideoChannelsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String note;
	private String savedId;
	private List<VideoChannelDto> channels = new ArrayList<>();
	private List<ChannelBlogDto> blogs;
	private List<ChannelBlogPostDto> blogPosts = new ArrayList<>();

	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public String getSavedId() { return savedId; }
	public void setSavedId(String savedId) { this.savedId = savedId; }
	public List<VideoChannelDto> getChannels() { return channels; }
	public void setChannels(List<VideoChannelDto> channels) { this.channels = channels == null ? new ArrayList<>() : channels; }
	public List<ChannelBlogDto> getBlogs() { return blogs; }
	public void setBlogs(List<ChannelBlogDto> blogs) { this.blogs = blogs; }
	public List<ChannelBlogPostDto> getBlogPosts() { return blogPosts; }
	public void setBlogPosts(List<ChannelBlogPostDto> blogPosts) { this.blogPosts = blogPosts == null ? new ArrayList<>() : blogPosts; }
}
