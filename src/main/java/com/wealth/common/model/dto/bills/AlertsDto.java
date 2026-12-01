package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The alerts list. linked: how many alerts were found paid and linked to their transaction just now. windowDays: how many days before its date an alert shows.
public class AlertsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<AlertDto> items = new ArrayList<>();
	private int linked;
	private int windowDays;

	public List<AlertDto> getItems() {
		return items;
	}

	public void setItems(List<AlertDto> items) {
		this.items = items;
	}

	public int getLinked() {
		return linked;
	}

	public void setLinked(int linked) {
		this.linked = linked;
	}

	public int getWindowDays() {
		return windowDays;
	}

	public void setWindowDays(int windowDays) {
		this.windowDays = windowDays;
	}
}
