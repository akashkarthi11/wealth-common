package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// Connect a channel's YouTube with Google. To start: id (the channel) and redirectUri; the answer carries url, Google's page to open.
// To finish: code and state as Google sent them back, and the same redirectUri. A start not done says why in note.
public class VideoChannelConnectDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String redirectUri;
	private String code;
	private String state;
	private String url;
	private String note;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getRedirectUri() { return redirectUri; }
	public void setRedirectUri(String redirectUri) { this.redirectUri = redirectUri; }
	public String getCode() { return code; }
	public void setCode(String code) { this.code = code; }
	public String getState() { return state; }
	public void setState(String state) { this.state = state; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
}
