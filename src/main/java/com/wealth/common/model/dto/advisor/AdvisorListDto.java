package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.util.List;

// The Stock Advisor screen: whether the AI agent is set up and on (Connections, provider ai-agent), whether the caller may start a run by hand (an admin), and every stock anyone holds
// with its newest run. The list is the same for every user; a run of a new stock starts by itself.
public class AdvisorListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean agentReady;
	private boolean canRun;
	private List<AdvisorStockDto> stocks;

	public boolean isCanRun() {
		return canRun;
	}

	public void setCanRun(boolean canRun) {
		this.canRun = canRun;
	}

	public boolean isAgentReady() {
		return agentReady;
	}

	public void setAgentReady(boolean agentReady) {
		this.agentReady = agentReady;
	}

	public List<AdvisorStockDto> getStocks() {
		return stocks;
	}

	public void setStocks(List<AdvisorStockDto> stocks) {
		this.stocks = stocks;
	}
}
