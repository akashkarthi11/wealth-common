package com.wealth.common.model.dto.jobs;

import java.io.Serializable;
import java.util.List;
// What the Job search screen shows: the saved answers (null before the first save) and the search links built from them.
public class JobSearchDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private JobProfileDto profile;
	private List<JobLinkDto> links = new java.util.ArrayList<>();

	public JobProfileDto getProfile() { return profile; }
	public void setProfile(JobProfileDto profile) { this.profile = profile; }
	public List<JobLinkDto> getLinks() { return links; }
	public void setLinks(List<JobLinkDto> links) { this.links = links; }
}
