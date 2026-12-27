package com.wealth.common.model.dto.blog;

import java.io.Serializable;

// The post to open, by its short name.
public class BlogPostRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String slug;

	public String getSlug() { return slug; }
	public void setSlug(String slug) { this.slug = slug; }
}
