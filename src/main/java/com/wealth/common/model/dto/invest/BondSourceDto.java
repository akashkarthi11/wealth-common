package com.wealth.common.model.dto.invest;

import java.io.Serializable;

// One page a bond lookup read and the terms that page states; terms is null when the page gave none that could be read.
public class BondSourceDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String url;
	private String title;
	private BondTermsDto terms;

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BondTermsDto getTerms() {
		return terms;
	}

	public void setTerms(BondTermsDto terms) {
		this.terms = terms;
	}
}
