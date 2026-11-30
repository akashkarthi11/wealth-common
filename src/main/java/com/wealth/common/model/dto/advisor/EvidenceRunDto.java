package com.wealth.common.model.dto.advisor;

import java.io.Serializable;

// Where the stock evidence collection is, or how it ended: running, the stocks to do, how many are done (processed), the statements newly stored, the stocks that already had the newest one
// (skipped, nothing downloaded), the stocks NSE lists no financial statement for (none: a fund, for example), the ones that failed, and a note.
public class EvidenceRunDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean running;
	private int stocks;
	private int processed;
	private int stored;
	private int skipped;
	private int none;
	private int failed;
	private int announcements;
	private int announcementsFailed;
	private int technicals;
	private int technicalsSkipped;
	private String note;

	public boolean isRunning() {
		return running;
	}

	public void setRunning(boolean running) {
		this.running = running;
	}

	public int getStocks() {
		return stocks;
	}

	public void setStocks(int stocks) {
		this.stocks = stocks;
	}

	public int getProcessed() {
		return processed;
	}

	public void setProcessed(int processed) {
		this.processed = processed;
	}

	public int getStored() {
		return stored;
	}

	public void setStored(int stored) {
		this.stored = stored;
	}

	public int getSkipped() {
		return skipped;
	}

	public void setSkipped(int skipped) {
		this.skipped = skipped;
	}

	public int getNone() {
		return none;
	}

	public void setNone(int none) {
		this.none = none;
	}

	public int getFailed() {
		return failed;
	}

	public void setFailed(int failed) {
		this.failed = failed;
	}

	public int getAnnouncements() {
		return announcements;
	}

	public void setAnnouncements(int announcements) {
		this.announcements = announcements;
	}

	public int getAnnouncementsFailed() {
		return announcementsFailed;
	}

	public void setAnnouncementsFailed(int announcementsFailed) {
		this.announcementsFailed = announcementsFailed;
	}

	public int getTechnicals() {
		return technicals;
	}

	public void setTechnicals(int technicals) {
		this.technicals = technicals;
	}

	public int getTechnicalsSkipped() {
		return technicalsSkipped;
	}

	public void setTechnicalsSkipped(int technicalsSkipped) {
		this.technicalsSkipped = technicalsSkipped;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}
