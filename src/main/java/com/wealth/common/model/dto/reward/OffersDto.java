package com.wealth.common.model.dto.reward;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The signed-in user's card offers.
public class OffersDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<OfferDto> offers = new ArrayList<>();

	public List<OfferDto> getOffers() {
		return offers;
	}

	public void setOffers(List<OfferDto> offers) {
		this.offers = offers;
	}
}
