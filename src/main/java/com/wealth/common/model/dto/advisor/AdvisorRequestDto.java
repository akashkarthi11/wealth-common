package com.wealth.common.model.dto.advisor;

import java.io.Serializable;

// What the Stock Advisor screen sends: the stock to research (symbol) or the run to read (runId); only the one the route needs is filled.
public class AdvisorRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String runId;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getRunId() {
		return runId;
	}

	public void setRunId(String runId) {
		this.runId = runId;
	}
}
