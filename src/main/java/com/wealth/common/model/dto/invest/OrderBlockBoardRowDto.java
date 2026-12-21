package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// One share on the Order Blocks board: label bullish, bearish or choppy; score 0 to 100; the nearest block in the label's direction with its distance from the price in percent; the support and resistance blocks. Figures that do not apply are null.
public class OrderBlockBoardRowDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String symbol;
	private String name;
	private String industry;
	private Double lastPrice;
	private Double changePct;
	private String biasDay;
	private String bias15m;
	private String label;
	private int score;
	private String zoneType;
	private String zoneState;
	private Double zoneLow;
	private Double zoneHigh;
	private Double zoneDistancePct;
	private Double supportLow;
	private Double supportHigh;
	private Double resistanceLow;
	private Double resistanceHigh;
	private Double atrPct;
	private String signal;
	// The AI agent's check (confirm, caution or reject), its confidence, rationale, the indicators it relied on as JSON text, and the day it was made; null until verified.
	private String aiVerdict;
	private Integer aiConfidence;
	private String aiRationale;
	private String aiDetail;
	private String aiVerifiedOn;
	private String weekBias;
	private Double weekSupportLow;
	private Double weekSupportHigh;
	private String weekSupportState;
	private Double weekSupportDistancePct;
	private Double weekResistanceLow;
	private Double weekResistanceHigh;
	private String weekResistanceState;
	private Double weekResistanceDistancePct;
	private String scannedAt;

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

	public String getIndustry() {
		return industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public Double getLastPrice() {
		return lastPrice;
	}

	public void setLastPrice(Double lastPrice) {
		this.lastPrice = lastPrice;
	}

	public Double getChangePct() {
		return changePct;
	}

	public void setChangePct(Double changePct) {
		this.changePct = changePct;
	}

	public String getBiasDay() {
		return biasDay;
	}

	public void setBiasDay(String biasDay) {
		this.biasDay = biasDay;
	}

	public String getBias15m() {
		return bias15m;
	}

	public void setBias15m(String bias15m) {
		this.bias15m = bias15m;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public String getZoneType() {
		return zoneType;
	}

	public void setZoneType(String zoneType) {
		this.zoneType = zoneType;
	}

	public String getZoneState() {
		return zoneState;
	}

	public void setZoneState(String zoneState) {
		this.zoneState = zoneState;
	}

	public Double getZoneLow() {
		return zoneLow;
	}

	public void setZoneLow(Double zoneLow) {
		this.zoneLow = zoneLow;
	}

	public Double getZoneHigh() {
		return zoneHigh;
	}

	public void setZoneHigh(Double zoneHigh) {
		this.zoneHigh = zoneHigh;
	}

	public Double getZoneDistancePct() {
		return zoneDistancePct;
	}

	public void setZoneDistancePct(Double zoneDistancePct) {
		this.zoneDistancePct = zoneDistancePct;
	}

	public Double getSupportLow() {
		return supportLow;
	}

	public void setSupportLow(Double supportLow) {
		this.supportLow = supportLow;
	}

	public Double getSupportHigh() {
		return supportHigh;
	}

	public void setSupportHigh(Double supportHigh) {
		this.supportHigh = supportHigh;
	}

	public Double getResistanceLow() {
		return resistanceLow;
	}

	public void setResistanceLow(Double resistanceLow) {
		this.resistanceLow = resistanceLow;
	}

	public Double getResistanceHigh() {
		return resistanceHigh;
	}

	public void setResistanceHigh(Double resistanceHigh) {
		this.resistanceHigh = resistanceHigh;
	}

	public String getScannedAt() {
		return scannedAt;
	}

	public void setScannedAt(String scannedAt) {
		this.scannedAt = scannedAt;
	}

	public String getAiVerdict() {
		return aiVerdict;
	}

	public void setAiVerdict(String aiVerdict) {
		this.aiVerdict = aiVerdict;
	}

	public Integer getAiConfidence() {
		return aiConfidence;
	}

	public void setAiConfidence(Integer aiConfidence) {
		this.aiConfidence = aiConfidence;
	}

	public String getAiRationale() {
		return aiRationale;
	}

	public void setAiRationale(String aiRationale) {
		this.aiRationale = aiRationale;
	}

	public String getAiDetail() {
		return aiDetail;
	}

	public void setAiDetail(String aiDetail) {
		this.aiDetail = aiDetail;
	}

	public String getAiVerifiedOn() {
		return aiVerifiedOn;
	}

	public void setAiVerifiedOn(String aiVerifiedOn) {
		this.aiVerifiedOn = aiVerifiedOn;
	}

	public String getSignal() {
		return signal;
	}

	public void setSignal(String signal) {
		this.signal = signal;
	}

	public Double getAtrPct() {
		return atrPct;
	}

	public void setAtrPct(Double atrPct) {
		this.atrPct = atrPct;
	}

	public String getWeekBias() {
		return weekBias;
	}

	public void setWeekBias(String weekBias) {
		this.weekBias = weekBias;
	}

	public Double getWeekSupportLow() {
		return weekSupportLow;
	}

	public void setWeekSupportLow(Double weekSupportLow) {
		this.weekSupportLow = weekSupportLow;
	}

	public Double getWeekSupportHigh() {
		return weekSupportHigh;
	}

	public void setWeekSupportHigh(Double weekSupportHigh) {
		this.weekSupportHigh = weekSupportHigh;
	}

	public String getWeekSupportState() {
		return weekSupportState;
	}

	public void setWeekSupportState(String weekSupportState) {
		this.weekSupportState = weekSupportState;
	}

	public Double getWeekSupportDistancePct() {
		return weekSupportDistancePct;
	}

	public void setWeekSupportDistancePct(Double weekSupportDistancePct) {
		this.weekSupportDistancePct = weekSupportDistancePct;
	}

	public Double getWeekResistanceLow() {
		return weekResistanceLow;
	}

	public void setWeekResistanceLow(Double weekResistanceLow) {
		this.weekResistanceLow = weekResistanceLow;
	}

	public Double getWeekResistanceHigh() {
		return weekResistanceHigh;
	}

	public void setWeekResistanceHigh(Double weekResistanceHigh) {
		this.weekResistanceHigh = weekResistanceHigh;
	}

	public String getWeekResistanceState() {
		return weekResistanceState;
	}

	public void setWeekResistanceState(String weekResistanceState) {
		this.weekResistanceState = weekResistanceState;
	}

	public Double getWeekResistanceDistancePct() {
		return weekResistanceDistancePct;
	}

	public void setWeekResistanceDistancePct(Double weekResistanceDistancePct) {
		this.weekResistanceDistancePct = weekResistanceDistancePct;
	}
}
