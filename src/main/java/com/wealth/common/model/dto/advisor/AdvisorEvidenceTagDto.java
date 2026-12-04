package com.wealth.common.model.dto.advisor;

import java.io.Serializable;

// One evidence type the CIO's evidence gate reasoned over (for example "financial_statement" or "technical_indicator"): present = it was verified and used, absent = it was required but missing.
public class AdvisorEvidenceTagDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String label;
	private boolean present;

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public boolean isPresent() {
		return present;
	}

	public void setPresent(boolean present) {
		this.present = present;
	}
}
