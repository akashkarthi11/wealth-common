package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

// One share AI Discover listed: its evidence was complete and the Stock Advisor debate (runId) ended in BUY. buyPrice is the highest price the decision would still buy at; allocationPct is the
// share of a portfolio it suggests. quantity and amount are worked out for the caller from their own holdings (null when the caller holds nothing priced); quantity 0 means one share costs more than that share.
public class DiscoverIdeaDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String company;
	private String runId;
	private Timestamp foundAt;
	private Timestamp expiresAt;
	private Integer confidence;
	private BigDecimal buyPrice;
	private BigDecimal allocationPct;
	private Long quantity;
	private BigDecimal amount;
	private String reason;
	private String risk;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getRunId() {
		return runId;
	}

	public void setRunId(String runId) {
		this.runId = runId;
	}

	public Timestamp getFoundAt() {
		return foundAt;
	}

	public void setFoundAt(Timestamp foundAt) {
		this.foundAt = foundAt;
	}

	public Timestamp getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(Timestamp expiresAt) {
		this.expiresAt = expiresAt;
	}

	public Integer getConfidence() {
		return confidence;
	}

	public void setConfidence(Integer confidence) {
		this.confidence = confidence;
	}

	public BigDecimal getBuyPrice() {
		return buyPrice;
	}

	public void setBuyPrice(BigDecimal buyPrice) {
		this.buyPrice = buyPrice;
	}

	public BigDecimal getAllocationPct() {
		return allocationPct;
	}

	public void setAllocationPct(BigDecimal allocationPct) {
		this.allocationPct = allocationPct;
	}

	public Long getQuantity() {
		return quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getRisk() {
		return risk;
	}

	public void setRisk(String risk) {
		this.risk = risk;
	}
}
