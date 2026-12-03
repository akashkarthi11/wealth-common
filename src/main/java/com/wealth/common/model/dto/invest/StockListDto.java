package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The answer of a stock search: the best matches, how many shares the list holds, and when it was last refreshed (ISO time, empty while the list is empty).
public class StockListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<StockDto> stocks = new ArrayList<>();
	private long total;
	private String refreshedAt;

	public List<StockDto> getStocks() {
		return stocks;
	}

	public void setStocks(List<StockDto> stocks) {
		this.stocks = stocks;
	}

	public long getTotal() {
		return total;
	}

	public void setTotal(long total) {
		this.total = total;
	}

	public String getRefreshedAt() {
		return refreshedAt;
	}

	public void setRefreshedAt(String refreshedAt) {
		this.refreshedAt = refreshedAt;
	}
}
