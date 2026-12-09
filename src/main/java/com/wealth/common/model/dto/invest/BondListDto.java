package com.wealth.common.model.dto.invest;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// The caller's bond holdings, the one maturing first on top.
public class BondListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<BondDto> bonds = new ArrayList<>();

	public List<BondDto> getBonds() {
		return bonds;
	}

	public void setBonds(List<BondDto> bonds) {
		this.bonds = bonds;
	}
}
