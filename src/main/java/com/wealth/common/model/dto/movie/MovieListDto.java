package com.wealth.common.model.dto.movie;

import java.io.Serializable;
import java.util.List;

// The movies (newest first, deleted ones left out) and the disk figures: used by movies, the quota, free space on the movie disk and the largest file allowed.
public class MovieListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<MovieDto> rows;
	private long usedBytes;
	private long quotaBytes;
	private long freeBytes;
	private long maxFileBytes;

	public List<MovieDto> getRows() {
		return rows;
	}

	public void setRows(List<MovieDto> rows) {
		this.rows = rows;
	}

	public long getUsedBytes() {
		return usedBytes;
	}

	public void setUsedBytes(long usedBytes) {
		this.usedBytes = usedBytes;
	}

	public long getQuotaBytes() {
		return quotaBytes;
	}

	public void setQuotaBytes(long quotaBytes) {
		this.quotaBytes = quotaBytes;
	}

	public long getFreeBytes() {
		return freeBytes;
	}

	public void setFreeBytes(long freeBytes) {
		this.freeBytes = freeBytes;
	}

	public long getMaxFileBytes() {
		return maxFileBytes;
	}

	public void setMaxFileBytes(long maxFileBytes) {
		this.maxFileBytes = maxFileBytes;
	}
}
