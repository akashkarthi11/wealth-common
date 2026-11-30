package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.util.List;

// The Stock Advisor screen: whether the AI agent is set up and on (Connections, provider ai-agent), and every stock the user holds with its newest run.
public class AdvisorListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean agentReady;
	private List<AdvisorStockDto> stocks;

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
