package com.wealth.common.model.dto.people;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The aliases now remembered for the person (the ones already saved are listed too).
public class AliasLinkResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String person;
	private List<String> aliases = new ArrayList<>();

	public String getPerson() {
		return person;
	}

	public void setPerson(String person) {
		this.person = person;
	}

	public List<String> getAliases() {
		return aliases;
	}

	public void setAliases(List<String> aliases) {
		this.aliases = aliases;
	}
}
