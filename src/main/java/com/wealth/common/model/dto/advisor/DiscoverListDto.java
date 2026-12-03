package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

// The AI Discover screen: only the shares that passed (ideas, newest first), how many are wanted at once, and where the search stands. examining is the share being looked at now with its
// run (examiningRunId) once its debate has started; examinedToday and examinedTotal count the shares looked at; lastExaminedAt is when the last one finished. portfolioValue is the
// caller's own priced holdings in rupees, the base of each idea's quantity.
public class DiscoverListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<DiscoverIdeaDto> ideas;
	private int wanted;
	private boolean agentReady;
	private boolean searching;
	private String status;
	private String examining;
	private String examiningRunId;
	private int examinedToday;
	private int examinedTotal;
	private int universe;
	private Timestamp lastExaminedAt;
	private BigDecimal portfolioValue;

	public List<DiscoverIdeaDto> getIdeas() {
		return ideas;
	}

	public void setIdeas(List<DiscoverIdeaDto> ideas) {
		this.ideas = ideas;
	}

	public int getWanted() {
		return wanted;
	}

	public void setWanted(int wanted) {
		this.wanted = wanted;
	}

	public boolean isAgentReady() {
		return agentReady;
	}

	public void setAgentReady(boolean agentReady) {
		this.agentReady = agentReady;
	}

	public boolean isSearching() {
		return searching;
	}

	public void setSearching(boolean searching) {
		this.searching = searching;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getExamining() {
		return examining;
	}

	public void setExamining(String examining) {
		this.examining = examining;
	}

	public String getExaminingRunId() {
		return examiningRunId;
	}

	public void setExaminingRunId(String examiningRunId) {
		this.examiningRunId = examiningRunId;
	}

	public int getExaminedToday() {
		return examinedToday;
	}

	public void setExaminedToday(int examinedToday) {
		this.examinedToday = examinedToday;
	}

	public int getExaminedTotal() {
		return examinedTotal;
	}

	public void setExaminedTotal(int examinedTotal) {
		this.examinedTotal = examinedTotal;
	}

	public int getUniverse() {
		return universe;
	}

	public void setUniverse(int universe) {
		this.universe = universe;
	}

	public Timestamp getLastExaminedAt() {
		return lastExaminedAt;
	}

	public void setLastExaminedAt(Timestamp lastExaminedAt) {
		this.lastExaminedAt = lastExaminedAt;
	}

	public BigDecimal getPortfolioValue() {
		return portfolioValue;
	}

	public void setPortfolioValue(BigDecimal portfolioValue) {
		this.portfolioValue = portfolioValue;
	}
}
