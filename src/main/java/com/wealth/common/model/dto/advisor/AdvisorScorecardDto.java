package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// How the Stock Advisor's past BUY/HOLD/SELL calls have turned out, judged against the stock's own move (no index price is stored, so there is no NIFTY50 comparison yet). judged is how many
// calls already have a real outcome; correct is how many of those matched. pending calls have not reached their horizon yet or are waiting for the daily evaluation; invalid calls could never
// be matched to a stored price near their target day. byAction and byDebateLength break judged and correct down; calls lists every prediction, newest first, for a per-stock history.
public class AdvisorScorecardDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int judged;
	private int correct;
	private int pending;
	private int invalid;
	private List<AdvisorScorecardGroupDto> byAction = new ArrayList<>();
	private List<AdvisorScorecardGroupDto> byDebateLength = new ArrayList<>();
	private List<AdvisorPredictionDto> calls = new ArrayList<>();

	public int getJudged() {
		return judged;
	}

	public void setJudged(int judged) {
		this.judged = judged;
	}

	public int getCorrect() {
		return correct;
	}

	public void setCorrect(int correct) {
		this.correct = correct;
	}

	public int getPending() {
		return pending;
	}

	public void setPending(int pending) {
		this.pending = pending;
	}

	public int getInvalid() {
		return invalid;
	}

	public void setInvalid(int invalid) {
		this.invalid = invalid;
	}

	public List<AdvisorScorecardGroupDto> getByAction() {
		return byAction;
	}

	public void setByAction(List<AdvisorScorecardGroupDto> byAction) {
		this.byAction = byAction;
	}

	public List<AdvisorScorecardGroupDto> getByDebateLength() {
		return byDebateLength;
	}

	public void setByDebateLength(List<AdvisorScorecardGroupDto> byDebateLength) {
		this.byDebateLength = byDebateLength;
	}

	public List<AdvisorPredictionDto> getCalls() {
		return calls;
	}

	public void setCalls(List<AdvisorPredictionDto> calls) {
		this.calls = calls;
	}
}
