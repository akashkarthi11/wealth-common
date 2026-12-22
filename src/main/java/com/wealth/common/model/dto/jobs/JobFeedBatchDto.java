package com.wealth.common.model.dto.jobs;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The postings one search returned, handed from the BFF to the BSS.
public class JobFeedBatchDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String what;
	private String place;
	private List<JobFeedPostingDto> postings = new ArrayList<>();

	public String getWhat() { return what; }
	public void setWhat(String what) { this.what = what; }
	public String getPlace() { return place; }
	public void setPlace(String place) { this.place = place; }
	public List<JobFeedPostingDto> getPostings() { return postings; }
	public void setPostings(List<JobFeedPostingDto> postings) { this.postings = postings; }
}
