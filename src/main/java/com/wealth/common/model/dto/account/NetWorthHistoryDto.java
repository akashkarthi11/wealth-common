package com.wealth.common.model.dto.account;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Oldest day first.
public class NetWorthHistoryDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<NetWorthPointDto> points = new ArrayList<>();

	public List<NetWorthPointDto> getPoints() {
		return points;
	}

	public void setPoints(List<NetWorthPointDto> points) {
		this.points = points;
	}
}
