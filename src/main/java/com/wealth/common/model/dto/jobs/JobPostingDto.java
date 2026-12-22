package com.wealth.common.model.dto.jobs;

import java.io.Serializable;

// One collected posting as a user sees it, with how well it fits their answers (0 to 100).
public class JobPostingDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String source;
	private String title;
	private String company;
	private String location;
	private String postedOn;
	private String url;
	private int score;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getSource() { return source; }
	public void setSource(String source) { this.source = source; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getCompany() { return company; }
	public void setCompany(String company) { this.company = company; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
	public String getPostedOn() { return postedOn; }
	public void setPostedOn(String postedOn) { this.postedOn = postedOn; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public int getScore() { return score; }
	public void setScore(int score) { this.score = score; }
}
