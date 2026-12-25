package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.util.List;

import com.wealth.common.model.dto.invest.InvestmentsDto;

// The answer of the one call for all holdings: one row per broker, and every holding of the user after the fetch.
public class BrokerFetchAllDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<BrokerFetchRowDto> brokers;
	private InvestmentsDto investments;

	public List<BrokerFetchRowDto> getBrokers() {
		return brokers;
	}

	public void setBrokers(List<BrokerFetchRowDto> brokers) {
		this.brokers = brokers;
	}

	public InvestmentsDto getInvestments() {
		return investments;
	}

	public void setInvestments(InvestmentsDto investments) {
		this.investments = investments;
	}
}
