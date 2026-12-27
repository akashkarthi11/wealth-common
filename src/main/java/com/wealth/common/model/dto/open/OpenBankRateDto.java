package com.wealth.common.model.dto.open;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// One bank's published savings rate for the public page. checkedOn is the day its page was last seen to say so.
public class OpenBankRateDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String bank;
	private String url;
	private String paid;
	private String checkedOn;
	private List<OpenRateSlabDto> slabs = new ArrayList<>();

	public String getBank() { return bank; }
	public void setBank(String bank) { this.bank = bank; }
	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }
	public String getPaid() { return paid; }
	public void setPaid(String paid) { this.paid = paid; }
	public String getCheckedOn() { return checkedOn; }
	public void setCheckedOn(String checkedOn) { this.checkedOn = checkedOn; }
	public List<OpenRateSlabDto> getSlabs() { return slabs; }
	public void setSlabs(List<OpenRateSlabDto> slabs) { this.slabs = slabs; }
}
