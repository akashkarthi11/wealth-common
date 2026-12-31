package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// What the app's last SEO run found for a channel's blog. ranAt and sitemapAt: yyyy-MM-ddTHH:mm in India. ok false = the run failed (note says why).
// online: posts online; linked: of those, with "Read next" links; asked and listed: posts Google was asked about and those it lists (listedUrls).
// googleNote: why Google was not asked or did not answer; null when it did.
public class ChannelBlogSeoDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ranAt;
	private boolean ok;
	private String note;
	private int online;
	private int linked;
	private String sitemapAt;
	private int asked;
	private int listed;
	private String googleNote;
	private List<ChannelBlogFixDto> toFix = new ArrayList<>();
	private List<String> listedUrls = new ArrayList<>();

	public String getRanAt() { return ranAt; }
	public void setRanAt(String ranAt) { this.ranAt = ranAt; }
	public boolean isOk() { return ok; }
	public void setOk(boolean ok) { this.ok = ok; }
	public String getNote() { return note; }
	public void setNote(String note) { this.note = note; }
	public int getOnline() { return online; }
	public void setOnline(int online) { this.online = online; }
	public int getLinked() { return linked; }
	public void setLinked(int linked) { this.linked = linked; }
	public String getSitemapAt() { return sitemapAt; }
	public void setSitemapAt(String sitemapAt) { this.sitemapAt = sitemapAt; }
	public int getAsked() { return asked; }
	public void setAsked(int asked) { this.asked = asked; }
	public int getListed() { return listed; }
	public void setListed(int listed) { this.listed = listed; }
	public String getGoogleNote() { return googleNote; }
	public void setGoogleNote(String googleNote) { this.googleNote = googleNote; }
	public List<ChannelBlogFixDto> getToFix() { return toFix; }
	public void setToFix(List<ChannelBlogFixDto> toFix) { this.toFix = toFix == null ? new ArrayList<>() : toFix; }
	public List<String> getListedUrls() { return listedUrls; }
	public void setListedUrls(List<String> listedUrls) { this.listedUrls = listedUrls == null ? new ArrayList<>() : listedUrls; }
}
