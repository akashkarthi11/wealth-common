package com.wealth.common.model.dto.passkey;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The signed-in user's passkeys, newest first.
public class PasskeyListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<PasskeyDto> items = new ArrayList<>();

	public List<PasskeyDto> getItems() {
		return items;
	}

	public void setItems(List<PasskeyDto> items) {
		this.items = items;
	}
}
