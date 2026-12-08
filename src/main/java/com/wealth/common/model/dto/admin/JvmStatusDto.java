package com.wealth.common.model.dto.admin;

import java.io.Serializable;
import java.util.List;

// The memory and threads of the BSS Java process, in bytes. The Long fields are empty when the server does not give them (they come from /proc).
public class JvmStatusDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private long uptimeSeconds;
	private long heapUsed;
	private long heapCommitted;
	private long heapMax;
	private long nonHeapUsed;
	private long nonHeapCommitted;
	private Long processRss;
	private Long processSwap;
	private Long systemTotal;
	private Long systemAvailable;
	private int threads;
	private int peakThreads;
	private long loadedClasses;
	private long gcCount;
	private long gcTimeMs;
	private List<JvmPoolDto> pools;
	private List<JvmPoolDto> buffers;
	private long takenAt;

	public long getUptimeSeconds() {
		return uptimeSeconds;
	}

	public void setUptimeSeconds(long uptimeSeconds) {
		this.uptimeSeconds = uptimeSeconds;
	}

	public long getHeapUsed() {
		return heapUsed;
	}

	public void setHeapUsed(long heapUsed) {
		this.heapUsed = heapUsed;
	}

	public long getHeapCommitted() {
		return heapCommitted;
	}

	public void setHeapCommitted(long heapCommitted) {
		this.heapCommitted = heapCommitted;
	}

	public long getHeapMax() {
		return heapMax;
	}

	public void setHeapMax(long heapMax) {
		this.heapMax = heapMax;
	}

	public long getNonHeapUsed() {
		return nonHeapUsed;
	}

	public void setNonHeapUsed(long nonHeapUsed) {
		this.nonHeapUsed = nonHeapUsed;
	}

	public long getNonHeapCommitted() {
		return nonHeapCommitted;
	}

	public void setNonHeapCommitted(long nonHeapCommitted) {
		this.nonHeapCommitted = nonHeapCommitted;
	}

	public Long getProcessRss() {
		return processRss;
	}

	public void setProcessRss(Long processRss) {
		this.processRss = processRss;
	}

	public Long getProcessSwap() {
		return processSwap;
	}

	public void setProcessSwap(Long processSwap) {
		this.processSwap = processSwap;
	}

	public Long getSystemTotal() {
		return systemTotal;
	}

	public void setSystemTotal(Long systemTotal) {
		this.systemTotal = systemTotal;
	}

	public Long getSystemAvailable() {
		return systemAvailable;
	}

	public void setSystemAvailable(Long systemAvailable) {
		this.systemAvailable = systemAvailable;
	}

	public int getThreads() {
		return threads;
	}

	public void setThreads(int threads) {
		this.threads = threads;
	}

	public int getPeakThreads() {
		return peakThreads;
	}

	public void setPeakThreads(int peakThreads) {
		this.peakThreads = peakThreads;
	}

	public long getLoadedClasses() {
		return loadedClasses;
	}

	public void setLoadedClasses(long loadedClasses) {
		this.loadedClasses = loadedClasses;
	}

	public long getGcCount() {
		return gcCount;
	}

	public void setGcCount(long gcCount) {
		this.gcCount = gcCount;
	}

	public long getGcTimeMs() {
		return gcTimeMs;
	}

	public void setGcTimeMs(long gcTimeMs) {
		this.gcTimeMs = gcTimeMs;
	}

	public List<JvmPoolDto> getPools() {
		return pools;
	}

	public void setPools(List<JvmPoolDto> pools) {
		this.pools = pools;
	}

	public List<JvmPoolDto> getBuffers() {
		return buffers;
	}

	public void setBuffers(List<JvmPoolDto> buffers) {
		this.buffers = buffers;
	}

	public long getTakenAt() {
		return takenAt;
	}

	public void setTakenAt(long takenAt) {
		this.takenAt = takenAt;
	}
}
