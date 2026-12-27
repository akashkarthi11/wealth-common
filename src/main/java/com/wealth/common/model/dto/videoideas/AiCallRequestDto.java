package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

// One call of an AI with a key. key and call are set by the UI route from the Authorization header and the address, ip by the BFF.
// The rest is what the AI sent: channelId, ideaId, kind, text and data, whichever the call uses.
public class AiCallRequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String key;
	private String call;
	private String ip;
	private String channelId;
	private String ideaId;
	private String kind;
	private String text;
	private Map<String, Object> data = new LinkedHashMap<>();

	public String getKey() { return key; }
	public void setKey(String key) { this.key = key; }
	public String getCall() { return call; }
	public void setCall(String call) { this.call = call; }
	public String getIp() { return ip; }
	public void setIp(String ip) { this.ip = ip; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public String getIdeaId() { return ideaId; }
	public void setIdeaId(String ideaId) { this.ideaId = ideaId; }
	public String getKind() { return kind; }
	public void setKind(String kind) { this.kind = kind; }
	public String getText() { return text; }
	public void setText(String text) { this.text = text; }
	public Map<String, Object> getData() { return data; }
	public void setData(Map<String, Object> data) { this.data = data == null ? new LinkedHashMap<>() : data; }
}
