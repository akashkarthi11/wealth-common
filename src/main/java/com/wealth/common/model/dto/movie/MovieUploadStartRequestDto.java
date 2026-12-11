package com.wealth.common.model.dto.movie;

import java.io.Serializable;

// Starts a file upload: the title shown in the list, the file name (mp4 or webm) and its size in bytes.
public class MovieUploadStartRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String title;
	private String fileName;
	private long sizeBytes;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public long getSizeBytes() {
		return sizeBytes;
	}

	public void setSizeBytes(long sizeBytes) {
		this.sizeBytes = sizeBytes;
	}
}
