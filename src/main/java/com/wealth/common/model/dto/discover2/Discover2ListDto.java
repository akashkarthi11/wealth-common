package com.wealth.common.model.dto.discover2;

import java.io.Serializable;
import java.util.List;

// The AI Discover 2 screen: where the scan stands and the latest ranked list (up to 10, fewer when fewer qualify).
public class Discover2ListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String status;
	private String note;
	private int universe;
	private int collected;
	private int shortlisted;
	private int researched;
	private boolean agentReady;
	private String scanId;
	private String updatedAt;
	private List<Discover2TopDto> top;
	private List<Discover2StockDto> shortlist;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public int getUniverse() {
		return universe;
	}

	public void setUniverse(int universe) {
		this.universe = universe;
	}

	public int getCollected() {
		return collected;
	}

	public void setCollected(int collected) {
		this.collected = collected;
	}

	public int getShortlisted() {
		return shortlisted;
	}

	public void setShortlisted(int shortlisted) {
		this.shortlisted = shortlisted;
	}

	public int getResearched() {
		return researched;
	}

	public void setResearched(int researched) {
		this.researched = researched;
	}

	public boolean isAgentReady() {
		return agentReady;
	}

	public void setAgentReady(boolean agentReady) {
		this.agentReady = agentReady;
	}

	public String getScanId() {
		return scanId;
	}

	public void setScanId(String scanId) {
		this.scanId = scanId;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}

	public List<Discover2TopDto> getTop() {
		return top;
	}

	public void setTop(List<Discover2TopDto> top) {
		this.top = top;
	}

	public List<Discover2StockDto> getShortlist() {
		return shortlist;
	}

	public void setShortlist(List<Discover2StockDto> shortlist) {
		this.shortlist = shortlist;
	}
}
