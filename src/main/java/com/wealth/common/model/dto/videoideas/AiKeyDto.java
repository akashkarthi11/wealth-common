package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// One key an AI tool uses for the video part. The key itself is never sent after it is made, only hint (its last 4 letters).
// channelIds empty = every channel of the user. Times are yyyy-MM-ddTHH:mm in India. In a request: name and channelIds to make one, id to cut one.
public class AiKeyDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String name;
	private String hint;
	private List<String> channelIds = new ArrayList<>();
	private List<String> channelNames = new ArrayList<>();
	private String createdAt;
	private String lastUsedAt;
	private String revokedAt;
	private boolean cut;
	private int callsToday;

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getHint() { return hint; }
	public void setHint(String hint) { this.hint = hint; }
	public List<String> getChannelIds() { return channelIds; }
	public void setChannelIds(List<String> channelIds) { this.channelIds = channelIds == null ? new ArrayList<>() : channelIds; }
	public List<String> getChannelNames() { return channelNames; }
	public void setChannelNames(List<String> channelNames) { this.channelNames = channelNames == null ? new ArrayList<>() : channelNames; }
	public String getCreatedAt() { return createdAt; }
	public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
	public String getLastUsedAt() { return lastUsedAt; }
	public void setLastUsedAt(String lastUsedAt) { this.lastUsedAt = lastUsedAt; }
	public String getRevokedAt() { return revokedAt; }
	public void setRevokedAt(String revokedAt) { this.revokedAt = revokedAt; }
	public boolean isCut() { return cut; }
	public void setCut(boolean cut) { this.cut = cut; }
	public int getCallsToday() { return callsToday; }
	public void setCallsToday(int callsToday) { this.callsToday = callsToday; }
}
