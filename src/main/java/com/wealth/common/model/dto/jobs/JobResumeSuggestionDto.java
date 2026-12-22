package com.wealth.common.model.dto.jobs;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// What the resume suggests for the questions. The user edits it before saving.
public class JobResumeSuggestionDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String targetRole;
	private BigDecimal experienceYears;
	private List<String> skills = new ArrayList<>();

	public String getTargetRole() { return targetRole; }
	public void setTargetRole(String targetRole) { this.targetRole = targetRole; }
	public BigDecimal getExperienceYears() { return experienceYears; }
	public void setExperienceYears(BigDecimal experienceYears) { this.experienceYears = experienceYears; }
	public List<String> getSkills() { return skills; }
	public void setSkills(List<String> skills) { this.skills = skills; }
}
