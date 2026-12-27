package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The AI access screen: the keys of the signed-in user and, when asked, the newest calls.
// newKey is filled only in the answer to a create, the one time the key is shown. A request not done says why in note.
public class AiKeysDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String note;
	private String newKey;
	private String address;
	private List<AiKeyDto> keys = new ArrayList<>();
	private List<AiKeyCallDto> calls = new ArrayList<>();

	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public String getNewKey() { return newKey; }
	public void setNewKey(String newKey) { this.newKey = newKey; }
	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }
	public List<AiKeyDto> getKeys() { return keys; }
	public void setKeys(List<AiKeyDto> keys) { this.keys = keys == null ? new ArrayList<>() : keys; }
	public List<AiKeyCallDto> getCalls() { return calls; }
	public void setCalls(List<AiKeyCallDto> calls) { this.calls = calls == null ? new ArrayList<>() : calls; }
}
