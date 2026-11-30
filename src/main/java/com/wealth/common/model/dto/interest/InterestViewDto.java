package com.wealth.common.model.dto.interest;

import java.io.Serializable;
import java.util.List;

// The Interest screen: the accounts that earn interest, the accounts still to set up, the latest interest entries and the choices the form offers.
public class InterestViewDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String month;
	private String today;
	private List<InterestSourceDto> sources;
	private List<InterestDayDto> days;
	private List<InterestUnlinkedDto> unlinked;
	private List<InterestHistoryDto> history;
	private List<String> frequencies;
	private List<String> fdPayouts;
	private List<String> fdCompoundings;
	private List<String> recordModes;
	private int ownMaxAgeDays;

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getToday() {
		return today;
	}

	public void setToday(String today) {
		this.today = today;
	}

	public List<InterestSourceDto> getSources() {
		return sources;
	}

	public void setSources(List<InterestSourceDto> sources) {
		this.sources = sources;
	}

	public List<InterestDayDto> getDays() {
		return days;
	}

	public void setDays(List<InterestDayDto> days) {
		this.days = days;
	}

	public List<InterestUnlinkedDto> getUnlinked() {
		return unlinked;
	}

	public void setUnlinked(List<InterestUnlinkedDto> unlinked) {
		this.unlinked = unlinked;
	}

	public List<InterestHistoryDto> getHistory() {
		return history;
	}

	public void setHistory(List<InterestHistoryDto> history) {
		this.history = history;
	}

	public List<String> getFrequencies() {
		return frequencies;
	}

	public void setFrequencies(List<String> frequencies) {
		this.frequencies = frequencies;
	}

	public List<String> getFdPayouts() {
		return fdPayouts;
	}

	public void setFdPayouts(List<String> fdPayouts) {
		this.fdPayouts = fdPayouts;
	}

	public List<String> getFdCompoundings() {
		return fdCompoundings;
	}

	public void setFdCompoundings(List<String> fdCompoundings) {
		this.fdCompoundings = fdCompoundings;
	}

	public List<String> getRecordModes() {
		return recordModes;
	}

	public void setRecordModes(List<String> recordModes) {
		this.recordModes = recordModes;
	}

	public int getOwnMaxAgeDays() {
		return ownMaxAgeDays;
	}

	public void setOwnMaxAgeDays(int ownMaxAgeDays) {
		this.ownMaxAgeDays = ownMaxAgeDays;
	}
}
