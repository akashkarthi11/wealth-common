package com.wealth.common.model.dto.transaction;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The caller's rules, by payee.
public class CategoryRuleListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<CategoryRuleDto> rules = new ArrayList<>();

	public List<CategoryRuleDto> getRules() {
		return rules;
	}

	public void setRules(List<CategoryRuleDto> rules) {
		this.rules = rules;
	}
}
