package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The Channels screen: the signed-in user's channels. After a save, savedId is the channel that was saved;
// a save that was not done leaves savedId empty and says why in note.
public class VideoChannelsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String note;
	private String savedId;
	private List<VideoChannelDto> channels = new ArrayList<>();

	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public String getSavedId() { return savedId; }
	public void setSavedId(String savedId) { this.savedId = savedId; }
	public List<VideoChannelDto> getChannels() { return channels; }
	public void setChannels(List<VideoChannelDto> channels) { this.channels = channels == null ? new ArrayList<>() : channels; }
}
