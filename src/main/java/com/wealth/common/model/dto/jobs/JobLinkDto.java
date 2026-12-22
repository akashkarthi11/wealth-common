package com.wealth.common.model.dto.jobs;

import java.io.Serializable;

// One search card: the site, a short label and the address to open in a new tab.
public class JobLinkDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String site;
	private String title;
	private String location;
	private String url;

	public String getSite() { return site; }
	public void setSite(String site) { this.site = site; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
}
