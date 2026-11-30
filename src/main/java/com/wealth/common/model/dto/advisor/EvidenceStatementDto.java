package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

// The newest financial statement stored for one held stock, read from the statement NSE filed: the company, the reporting period (2026-09) and a few headline figures in rupees (eps in rupees per
// share). status is "stored" when there is one and "none" when there is not; the figures are null when the filing does not carry them.
public class EvidenceStatementDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String company;
	private String period;
	private String consolidated;
	private Timestamp filedAt;
	private BigDecimal revenue;
	private BigDecimal netProfit;
	private BigDecimal eps;
	private BigDecimal totalAssets;
	private BigDecimal totalEquity;
	private String status;
	private int announcements;
	private Timestamp newestAnnouncementAt;
	private String newestAnnouncementCategory;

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

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getConsolidated() {
		return consolidated;
	}

	public void setConsolidated(String consolidated) {
		this.consolidated = consolidated;
	}

	public Timestamp getFiledAt() {
		return filedAt;
	}

	public void setFiledAt(Timestamp filedAt) {
		this.filedAt = filedAt;
	}

	public BigDecimal getRevenue() {
		return revenue;
	}

	public void setRevenue(BigDecimal revenue) {
		this.revenue = revenue;
	}

	public BigDecimal getNetProfit() {
		return netProfit;
	}

	public void setNetProfit(BigDecimal netProfit) {
		this.netProfit = netProfit;
	}

	public BigDecimal getEps() {
		return eps;
	}

	public void setEps(BigDecimal eps) {
		this.eps = eps;
	}

	public BigDecimal getTotalAssets() {
		return totalAssets;
	}

	public void setTotalAssets(BigDecimal totalAssets) {
		this.totalAssets = totalAssets;
	}

	public BigDecimal getTotalEquity() {
		return totalEquity;
	}

	public void setTotalEquity(BigDecimal totalEquity) {
		this.totalEquity = totalEquity;
	}

	public int getAnnouncements() {
		return announcements;
	}

	public void setAnnouncements(int announcements) {
		this.announcements = announcements;
	}

	public Timestamp getNewestAnnouncementAt() {
		return newestAnnouncementAt;
	}

	public void setNewestAnnouncementAt(Timestamp newestAnnouncementAt) {
		this.newestAnnouncementAt = newestAnnouncementAt;
	}

	public String getNewestAnnouncementCategory() {
		return newestAnnouncementCategory;
	}

	public void setNewestAnnouncementCategory(String newestAnnouncementCategory) {
		this.newestAnnouncementCategory = newestAnnouncementCategory;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
