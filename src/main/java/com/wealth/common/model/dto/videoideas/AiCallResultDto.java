package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

// The answer to an AI call. code: ok, key_invalid, too_many, channel_refused, unknown_call or refused; note says it in plain words.
// data holds what the call returns.
public class AiCallResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String call;
	private boolean ok;
	private String code;
	private String note;
	private Map<String, Object> data = new LinkedHashMap<>();

	public String getCall() { return call; }
	public void setCall(String call) { this.call = call; }
	public boolean isOk() { return ok; }
	public void setOk(boolean ok) { this.ok = ok; }
	public String getCode() { return code; }
	public void setCode(String code) { this.code = code; }
	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public Map<String, Object> getData() { return data; }
	public void setData(Map<String, Object> data) { this.data = data == null ? new LinkedHashMap<>() : data; }
}
