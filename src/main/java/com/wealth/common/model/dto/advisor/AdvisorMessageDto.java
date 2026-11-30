package com.wealth.common.model.dto.advisor;

import java.io.Serializable;
import java.sql.Timestamp;

// One saved debate message: who said it (speaker, type, round), a short summary, the full text, the stand taken (BUY, HOLD, SELL, DATA REQUIRED) and the model.
public class AdvisorMessageDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int sequenceNo;
	private int roundNo;
	private String speaker;
	private String messageType;
	private String summary;
	private String text;
	private String position;
	private String model;
	private Timestamp createdAt;

	public int getSequenceNo() {
		return sequenceNo;
	}

	public void setSequenceNo(int sequenceNo) {
		this.sequenceNo = sequenceNo;
	}

	public int getRoundNo() {
		return roundNo;
	}

	public void setRoundNo(int roundNo) {
		this.roundNo = roundNo;
	}

	public String getSpeaker() {
		return speaker;
	}

	public void setSpeaker(String speaker) {
		this.speaker = speaker;
	}

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
}
