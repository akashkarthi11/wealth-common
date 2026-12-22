package com.wealth.common.model.dto.jobs;

import java.io.Serializable;

// What reading the user's job alert emails found, and the screen after it.
public class JobAlertResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int mails;
	private int jobs;
	private JobSearchDto search;

	public int getMails() { return mails; }
	public void setMails(int mails) { this.mails = mails; }
	public int getJobs() { return jobs; }
	public void setJobs(int jobs) { this.jobs = jobs; }
	public JobSearchDto getSearch() { return search; }
	public void setSearch(JobSearchDto search) { this.search = search; }
}
