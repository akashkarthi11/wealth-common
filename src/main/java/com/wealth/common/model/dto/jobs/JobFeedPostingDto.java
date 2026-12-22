package com.wealth.common.model.dto.jobs;

import java.io.Serializable;

// One posting from the job feed. The id is ours and is empty on the way in.
public class JobFeedPostingDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String sourceId;
	private String source;
	private String title;
	private String company;
	private String location;
	private String description;
	private String postedOn;
	private String url;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getSourceId() { return sourceId; }
	public void setSourceId(String sourceId) { this.sourceId = sourceId; }
	public String getSource() { return source; }
	public void setSource(String source) { this.source = source; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getCompany() { return company; }
	public void setCompany(String company) { this.company = company; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public String getPostedOn() { return postedOn; }
	public void setPostedOn(String postedOn) { this.postedOn = postedOn; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
}
