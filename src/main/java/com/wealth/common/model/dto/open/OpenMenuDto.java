package com.wealth.common.model.dto.open;

import java.io.Serializable;

// One menu shown on the public blog: its key, its name and the path of its public page.
public class OpenMenuDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String key;
	private String label;
	private String path;

	public String getKey() { return key; }
	public void setKey(String key) { this.key = key; }
	public String getLabel() { return label; }
	public void setLabel(String label) { this.label = label; }
	public String getPath() { return path; }
	public void setPath(String path) { this.path = path; }
}
