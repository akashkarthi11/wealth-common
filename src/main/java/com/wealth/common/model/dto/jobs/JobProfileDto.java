package com.wealth.common.model.dto.jobs;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// The answers of one user to the Job search questions.
public class JobProfileDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String targetRole;
	private List<String> otherRoles = new ArrayList<>();
	private BigDecimal experienceYears;
	private List<String> skills = new ArrayList<>();
	private List<String> locations = new ArrayList<>();
	private String workMode;
	private BigDecimal expectedSalaryLakh;
	private Integer noticeDays;

	public String getTargetRole() { return targetRole; }
	public void setTargetRole(String targetRole) { this.targetRole = targetRole; }
	public List<String> getOtherRoles() { return otherRoles; }
	public void setOtherRoles(List<String> otherRoles) { this.otherRoles = otherRoles; }
	public BigDecimal getExperienceYears() { return experienceYears; }
	public void setExperienceYears(BigDecimal experienceYears) { this.experienceYears = experienceYears; }
	public List<String> getSkills() { return skills; }
	public void setSkills(List<String> skills) { this.skills = skills; }
	public List<String> getLocations() { return locations; }
	public void setLocations(List<String> locations) { this.locations = locations; }
	public String getWorkMode() { return workMode; }
	public void setWorkMode(String workMode) { this.workMode = workMode; }
	public BigDecimal getExpectedSalaryLakh() { return expectedSalaryLakh; }
	public void setExpectedSalaryLakh(BigDecimal expectedSalaryLakh) { this.expectedSalaryLakh = expectedSalaryLakh; }
	public Integer getNoticeDays() { return noticeDays; }
	public void setNoticeDays(Integer noticeDays) { this.noticeDays = noticeDays; }
}
