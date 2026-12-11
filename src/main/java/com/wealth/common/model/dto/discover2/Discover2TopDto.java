package com.wealth.common.model.dto.discover2;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

// One ranked share of the AI Discover 2 list. fairValue and entryPrice are null unless they could be worked out from stored figures; held and sameSectorHeld are for the caller.
public class Discover2TopDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int rank;
	private String symbol;
	private String name;
	private String sector;
	private BigDecimal price;
	private String thesis;
	private List<String> financialEvidence;
	private List<String> risks;
	private List<String> notAvailable;
	private String bear;
	private String base;
	private String bull;
	private String assumptions;
	private BigDecimal fairValue;
	private BigDecimal entryPrice;
	private BigDecimal score;
	private boolean held;
	private int sameSectorHeld;
	private List<Discover2NoteDto> notes;

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getThesis() {
		return thesis;
	}

	public void setThesis(String thesis) {
		this.thesis = thesis;
	}

	public List<String> getFinancialEvidence() {
		return financialEvidence;
	}

	public void setFinancialEvidence(List<String> financialEvidence) {
		this.financialEvidence = financialEvidence;
	}

	public List<String> getRisks() {
		return risks;
	}

	public void setRisks(List<String> risks) {
		this.risks = risks;
	}

	public List<String> getNotAvailable() {
		return notAvailable;
	}

	public void setNotAvailable(List<String> notAvailable) {
		this.notAvailable = notAvailable;
	}

	public String getBear() {
		return bear;
	}

	public void setBear(String bear) {
		this.bear = bear;
	}

	public String getBase() {
		return base;
	}

	public void setBase(String base) {
		this.base = base;
	}

	public String getBull() {
		return bull;
	}

	public void setBull(String bull) {
		this.bull = bull;
	}

	public String getAssumptions() {
		return assumptions;
	}

	public void setAssumptions(String assumptions) {
		this.assumptions = assumptions;
	}

	public BigDecimal getFairValue() {
		return fairValue;
	}

	public void setFairValue(BigDecimal fairValue) {
		this.fairValue = fairValue;
	}

	public BigDecimal getEntryPrice() {
		return entryPrice;
	}

	public void setEntryPrice(BigDecimal entryPrice) {
		this.entryPrice = entryPrice;
	}

	public BigDecimal getScore() {
		return score;
	}

	public void setScore(BigDecimal score) {
		this.score = score;
	}

	public boolean isHeld() {
		return held;
	}

	public void setHeld(boolean held) {
		this.held = held;
	}

	public int getSameSectorHeld() {
		return sameSectorHeld;
	}

	public void setSameSectorHeld(int sameSectorHeld) {
		this.sameSectorHeld = sameSectorHeld;
	}

	public List<Discover2NoteDto> getNotes() {
		return notes;
	}

	public void setNotes(List<Discover2NoteDto> notes) {
		this.notes = notes;
	}
}
