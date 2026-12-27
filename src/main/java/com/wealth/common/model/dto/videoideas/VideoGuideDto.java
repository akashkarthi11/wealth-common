package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// One version of one guide of a channel. kind: creator, seo, viewer_test, lessons. current = the version the AI reads.
// In a request: channelId and kind, with body to save a new version or version to put an older one back.
public class VideoGuideDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String channelId;
	private String kind;
	private Integer version;
	private String body;
	private String savedBy;
	private String createdAt;
	private boolean current;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public String getKind() { return kind; }
	public void setKind(String kind) { this.kind = kind; }
	public Integer getVersion() { return version; }
	public void setVersion(Integer version) { this.version = version; }
	public String getBody() { return body; }
	public void setBody(String body) { this.body = body; }
	public String getSavedBy() { return savedBy; }
	public void setSavedBy(String savedBy) { this.savedBy = savedBy; }
	public String getCreatedAt() { return createdAt; }
	public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
	public boolean isCurrent() { return current; }
	public void setCurrent(boolean current) { this.current = current; }
}
