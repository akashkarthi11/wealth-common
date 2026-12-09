package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// What a web lookup found about a bond. Nothing is saved: the owner checks the terms and saves them. found is false when no page stated any term; note then says why.
public class BondLookupDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private boolean found;
	private String note;
	// Field by field, the value most pages agree on.
	private BondTermsDto terms;
	// The fields only one page states.
	private List<String> unconfirmed = new ArrayList<>();
	// One line per field the pages disagree on, with each value and how many pages give it.
	private List<String> disagreements = new ArrayList<>();
	private List<BondSourceDto> sources = new ArrayList<>();

	public boolean isFound() {
		return found;
	}

	public void setFound(boolean found) {
		this.found = found;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public BondTermsDto getTerms() {
		return terms;
	}

	public void setTerms(BondTermsDto terms) {
		this.terms = terms;
	}

	public List<String> getUnconfirmed() {
		return unconfirmed;
	}

	public void setUnconfirmed(List<String> unconfirmed) {
		this.unconfirmed = unconfirmed;
	}

	public List<String> getDisagreements() {
		return disagreements;
	}

	public void setDisagreements(List<String> disagreements) {
		this.disagreements = disagreements;
	}

	public List<BondSourceDto> getSources() {
		return sources;
	}

	public void setSources(List<BondSourceDto> sources) {
		this.sources = sources;
	}
}
