package com.wealth.common.model.dto.life;

import java.io.Serializable;

// What a retirement goal would need a month if the user stopped working at another age; need is null when it cannot be reached.
public class LifePlannerAltDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int age;
	private Double need;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Double getNeed() {
		return need;
	}

	public void setNeed(Double need) {
		this.need = need;
	}
}
