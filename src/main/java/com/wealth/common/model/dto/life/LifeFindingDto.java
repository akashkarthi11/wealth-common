package com.wealth.common.model.dto.life;

import java.io.Serializable;
import java.math.BigDecimal;

// One thing AI Life found in the user's own figures, worked out by rule (no AI): level is act, watch or good; amount is the rupees a month it is about (null when it is not an amount);
// group names the spending group it is about, when there is one.
public class LifeFindingDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String kind;
	private String level;
	private String title;
	private String detail;
	private BigDecimal amount;
	private String group;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}
}
