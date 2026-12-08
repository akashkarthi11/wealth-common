package com.wealth.common.model.dto.admin;

import java.io.Serializable;

// One memory area of the Java process, in bytes. max is -1 when the area has no limit.
public class JvmPoolDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String name;
	private String kind;
	private long used;
	private long committed;
	private long max;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}

	public long getUsed() {
		return used;
	}

	public void setUsed(long used) {
		this.used = used;
	}

	public long getCommitted() {
		return committed;
	}

	public void setCommitted(long committed) {
		this.committed = committed;
	}

	public long getMax() {
		return max;
	}

	public void setMax(long max) {
		this.max = max;
	}
}
