package com.wealth.common.model.dto.bills;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The Subscriptions screen: the subscriptions and the repeating charges that could be added.
public class SubscriptionsDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<SubscriptionDto> subscriptions = new ArrayList<>();
	private List<SubscriptionSuggestionDto> suggestions = new ArrayList<>();

	public List<SubscriptionDto> getSubscriptions() {
		return subscriptions;
	}

	public void setSubscriptions(List<SubscriptionDto> subscriptions) {
		this.subscriptions = subscriptions;
	}

	public List<SubscriptionSuggestionDto> getSuggestions() {
		return suggestions;
	}

	public void setSuggestions(List<SubscriptionSuggestionDto> suggestions) {
		this.suggestions = suggestions;
	}
}
