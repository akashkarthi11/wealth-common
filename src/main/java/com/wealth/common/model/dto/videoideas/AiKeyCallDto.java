package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// One call an AI made with a key and how it ended (ok false = refused, note says why). calledAt is yyyy-MM-ddTHH:mm:ss in India.
public class AiKeyCallDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String keyId;
	private String keyName;
	private String channelId;
	private String channelName;
	private String ideaId;
	private String call;
	private boolean ok;
	private String note;
	private String calledAt;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getKeyId() { return keyId; }
	public void setKeyId(String keyId) { this.keyId = keyId; }
	public String getKeyName() { return keyName; }
	public void setKeyName(String keyName) { this.keyName = keyName; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public String getChannelName() { return channelName; }
	public void setChannelName(String channelName) { this.channelName = channelName; }
	public String getIdeaId() { return ideaId; }
	public void setIdeaId(String ideaId) { this.ideaId = ideaId; }
	public String getCall() { return call; }
	public void setCall(String call) { this.call = call; }
	public boolean isOk() { return ok; }
	public void setOk(boolean ok) { this.ok = ok; }
	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public String getCalledAt() { return calledAt; }
	public void setCalledAt(String calledAt) { this.calledAt = calledAt; }
}
