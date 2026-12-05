package com.wealth.common.model.dto.sms;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The reminders handed to the phone on this check-in (at most a few; empty when nothing waits).
public class SmsOutboxResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<SmsOutboxItemDto> items = new ArrayList<>();

	public List<SmsOutboxItemDto> getItems() {
		return items;
	}

	public void setItems(List<SmsOutboxItemDto> items) {
		this.items = items;
	}
}
