package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.List;

// The latest scan of every share in the list, best score first; scannedAt is the newest scan time (empty when nothing has been scanned yet).
public class OrderBlockBoardDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<OrderBlockBoardRowDto> rows;
	private String scannedAt;

	public List<OrderBlockBoardRowDto> getRows() {
		return rows;
	}

	public void setRows(List<OrderBlockBoardRowDto> rows) {
		this.rows = rows;
	}

	public String getScannedAt() {
		return scannedAt;
	}

	public void setScannedAt(String scannedAt) {
		this.scannedAt = scannedAt;
	}
}
