package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.sql.Timestamp;

// Where an Angel One price history fetch is, or how it ended: running, the stocks to do, how many are done (processed), how many gave their daily closes, how many were already up to date (skipped, no call), how many failed, the closes newly stored, the most days any stock now has, the newest day and a note.
public class BrokerHistoryResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean running;
	private int stocks;
	private int processed;
	private int fetched;
	private int skipped;
	private int failed;
	private int stored;
	private int days;
	private Timestamp last;
	private String note;

	public boolean isRunning() {
		return running;
	}

	public void setRunning(boolean running) {
		this.running = running;
	}

	public int getProcessed() {
		return processed;
	}

	public void setProcessed(int processed) {
		this.processed = processed;
	}

	public int getStocks() {
		return stocks;
	}

	public void setStocks(int stocks) {
		this.stocks = stocks;
	}

	public int getFetched() {
		return fetched;
	}

	public void setFetched(int fetched) {
		this.fetched = fetched;
	}

	public int getSkipped() {
		return skipped;
	}

	public void setSkipped(int skipped) {
		this.skipped = skipped;
	}

	public int getFailed() {
		return failed;
	}

	public void setFailed(int failed) {
		this.failed = failed;
	}

	public int getStored() {
		return stored;
	}

	public void setStored(int stored) {
		this.stored = stored;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public Timestamp getLast() {
		return last;
	}

	public void setLast(Timestamp last) {
		this.last = last;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}
