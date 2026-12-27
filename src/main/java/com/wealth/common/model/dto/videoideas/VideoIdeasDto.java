package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The Video ideas screen: the ideas, the last gathering run and whether one can be started. lastRunAt is a time with its offset (India time).
// channelId is the channel these ideas belong to (empty when the user has none); channels are all of the user's.
// today is the day in India (yyyy-MM-dd): the earliest day an idea can be planned for. youtubeReady = a YouTube key is saved and on, so a run also counts what people watch.
public class VideoIdeasDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean agentReady;
	private boolean youtubeReady;
	private boolean running;
	private String lastRunAt;
	private String lastRunStatus;
	private String lastRunNote;
	private Integer lastRunHeadlines;
	private Integer lastRunKept;
	private String note;
	private String today;
	private String channelId;
	private List<VideoChannelDto> channels = new ArrayList<>();
	private List<VideoIdeaDto> ideas = new ArrayList<>();
	// The YouTube report and the blog report, each only once it has been counted.
	private List<ChannelReportDto> reports = new ArrayList<>();

	public boolean isAgentReady() { return agentReady; }
	public void setAgentReady(boolean agentReady) { this.agentReady = agentReady; }
	public boolean isYoutubeReady() { return youtubeReady; }
	public void setYoutubeReady(boolean youtubeReady) { this.youtubeReady = youtubeReady; }
	public boolean isRunning() { return running; }
	public void setRunning(boolean running) { this.running = running; }
	public String getLastRunAt() { return lastRunAt; }
	public void setLastRunAt(String lastRunAt) { this.lastRunAt = lastRunAt; }
	public String getLastRunStatus() { return lastRunStatus; }
	public void setLastRunStatus(String lastRunStatus) { this.lastRunStatus = lastRunStatus; }
	public String getLastRunNote() { return lastRunNote; }
	public void setLastRunNote(String lastRunNote) { this.lastRunNote = lastRunNote; }
	public Integer getLastRunHeadlines() { return lastRunHeadlines; }
	public void setLastRunHeadlines(Integer lastRunHeadlines) { this.lastRunHeadlines = lastRunHeadlines; }
	public Integer getLastRunKept() { return lastRunKept; }
	public void setLastRunKept(Integer lastRunKept) { this.lastRunKept = lastRunKept; }
	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public String getToday() { return today; }
	public void setToday(String today) { this.today = today; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public List<VideoChannelDto> getChannels() { return channels; }
	public void setChannels(List<VideoChannelDto> channels) { this.channels = channels == null ? new ArrayList<>() : channels; }
	public List<VideoIdeaDto> getIdeas() { return ideas; }
	public void setIdeas(List<VideoIdeaDto> ideas) { this.ideas = ideas == null ? new ArrayList<>() : ideas; }
	public List<ChannelReportDto> getReports() { return reports; }
	public void setReports(List<ChannelReportDto> reports) { this.reports = reports == null ? new ArrayList<>() : reports; }
}
