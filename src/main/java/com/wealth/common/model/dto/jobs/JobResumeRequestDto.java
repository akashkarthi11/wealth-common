package com.wealth.common.model.dto.jobs;

import java.io.Serializable;

// A resume as a PDF in base64. It is read once and never stored.
public class JobResumeRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String contentBase64;

	public String getContentBase64() { return contentBase64; }
	public void setContentBase64(String contentBase64) { this.contentBase64 = contentBase64; }
}
