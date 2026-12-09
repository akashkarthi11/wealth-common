package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// One spending group of AI Life: what was spent in the last 30 days, the usual 30 days before (null when there is too little history), its share of the spending (percent), what came back against it (people only), how many payments,
// whether it is well above the usual (high) and the biggest payees of the last 30 days as text. type is need, want, cost, people or other.
public class LifeGroupDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String key;
	private String label;
	private String type;
	private BigDecimal last30;
	private BigDecimal usual;
	private BigDecimal share;
	private BigDecimal back;
	private int count;
	private boolean high;
	private List<String> top = new ArrayList<>();

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public BigDecimal getLast30() {
		return last30;
	}

	public void setLast30(BigDecimal last30) {
		this.last30 = last30;
	}

	public BigDecimal getUsual() {
		return usual;
	}

	public void setUsual(BigDecimal usual) {
		this.usual = usual;
	}

	public BigDecimal getShare() {
		return share;
	}

	public void setShare(BigDecimal share) {
		this.share = share;
	}

	public BigDecimal getBack() {
		return back;
	}

	public void setBack(BigDecimal back) {
		this.back = back;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public boolean isHigh() {
		return high;
	}

	public void setHigh(boolean high) {
		this.high = high;
	}

	public List<String> getTop() {
		return top;
	}

	public void setTop(List<String> top) {
		this.top = top;
	}
}
