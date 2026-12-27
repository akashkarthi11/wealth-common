package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// One idea for an explainer video. status: proposed, approved, rejected, expired, built or uploaded. origin: ai (gathered) or manual (typed by the owner). Days are yyyy-MM-dd.
// To add an own idea only channelId, title, angle, format and plannedOn are read; plannedOn may be empty and no channelId means the user's first channel. trend is empty for an own idea and for one gathered before trends were counted.
public class VideoIdeaDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String channelId;
	private String title;
	private String angle;
	private String whyNow;
	private String format;
	private String urgency;
	private String status;
	private String origin;
	private String foundOn;
	private String plannedOn;
	private String videoId;
	// When YouTube makes the uploaded video public, as a UTC time (2026-12-26T12:30:00Z); empty when no time was set.
	private String publishAt;
	private VideoIdeaTrendDto trend;
	private List<VideoIdeaSourceDto> sources = new ArrayList<>();

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getChannelId() { return channelId; }
	public void setChannelId(String channelId) { this.channelId = channelId; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getAngle() { return angle; }
	public void setAngle(String angle) { this.angle = angle; }
	public String getWhyNow() { return whyNow; }
	public void setWhyNow(String whyNow) { this.whyNow = whyNow; }
	public String getFormat() { return format; }
	public void setFormat(String format) { this.format = format; }
	public String getUrgency() { return urgency; }
	public void setUrgency(String urgency) { this.urgency = urgency; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getOrigin() { return origin; }
	public void setOrigin(String origin) { this.origin = origin; }
	public String getFoundOn() { return foundOn; }
	public void setFoundOn(String foundOn) { this.foundOn = foundOn; }
	public String getPlannedOn() { return plannedOn; }
	public void setPlannedOn(String plannedOn) { this.plannedOn = plannedOn; }
	public String getVideoId() { return videoId; }
	public void setVideoId(String videoId) { this.videoId = videoId; }
	public String getPublishAt() { return publishAt; }
	public void setPublishAt(String publishAt) { this.publishAt = publishAt; }
	public VideoIdeaTrendDto getTrend() { return trend; }
	public void setTrend(VideoIdeaTrendDto trend) { this.trend = trend; }
	public List<VideoIdeaSourceDto> getSources() { return sources; }
	public void setSources(List<VideoIdeaSourceDto> sources) { this.sources = sources == null ? new ArrayList<>() : sources; }
}
