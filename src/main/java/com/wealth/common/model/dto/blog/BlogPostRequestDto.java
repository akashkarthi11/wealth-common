package com.wealth.common.model.dto.blog;

import java.io.Serializable;

// The post to open, by its short name.
// channelId: the channel whose blog the post is on; empty = the first channel's blog.
public class BlogPostRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String slug;
	private String channelId;

	public String getSlug() { return slug; }
	public void setSlug(String slug) { this.slug = slug; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
}
