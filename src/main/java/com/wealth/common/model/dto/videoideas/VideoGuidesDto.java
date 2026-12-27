package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The Guides screen of one channel: guides = the current version of each kind, with its text;
// versions = every version of the kind asked for, newest first, without text. A save not done says why in note.
public class VideoGuidesDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String note;
	private String channelId;
	private List<VideoGuideDto> guides = new ArrayList<>();
	private List<VideoGuideDto> versions = new ArrayList<>();

	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public List<VideoGuideDto> getGuides() { return guides; }
	public void setGuides(List<VideoGuideDto> guides) { this.guides = guides == null ? new ArrayList<>() : guides; }
	public List<VideoGuideDto> getVersions() { return versions; }
	public void setVersions(List<VideoGuideDto> versions) { this.versions = versions == null ? new ArrayList<>() : versions; }
}
