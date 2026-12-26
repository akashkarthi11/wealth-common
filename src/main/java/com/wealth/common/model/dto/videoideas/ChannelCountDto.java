package com.wealth.common.model.dto.videoideas;

import java.io.Serializable;

// One line of a channel report: a day (yyyy-MM-dd), a search or a place people came from, and its count.
public class ChannelCountDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String label;
	private long count;

	public ChannelCountDto() {
	}

	public ChannelCountDto(String label, long count) {
		this.label = label;
		this.count = count;
	}

	public String getLabel() { return label; }
	public void setLabel(String label) { this.label = label; }
	public long getCount() { return count; }
	public void setCount(long count) { this.count = count; }
}
