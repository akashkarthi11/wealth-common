package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.util.List;

// The stock evidence screen: where the collection is, and every stock anyone holds with its newest stored financial statement (a stock with none is in the list with status "none").
public class EvidenceDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private EvidenceRunDto run;
	private List<EvidenceStatementDto> statements;

	public EvidenceRunDto getRun() {
		return run;
	}

	public void setRun(EvidenceRunDto run) {
		this.run = run;
	}

	public List<EvidenceStatementDto> getStatements() {
		return statements;
	}

	public void setStatements(List<EvidenceStatementDto> statements) {
		this.statements = statements;
	}
}
