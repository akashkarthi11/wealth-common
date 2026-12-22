package com.wealth.common.model.dto.jobs;

import java.io.Serializable;

// One search the nightly job must run: a job title and a place (empty = anywhere).
public class JobFeedTargetDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String what;
	private String place;

	public String getWhat() { return what; }
	public void setWhat(String what) { this.what = what; }
	public String getPlace() { return place; }
	public void setPlace(String place) { this.place = place; }
}
