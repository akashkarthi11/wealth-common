package com.wealth.common.model.dto.claudework;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Settings > Claude work: the counts, the agents working now and the newest work items (rows of wealth_job_queue whose handler is claude_agent).
public class ClaudeWorkResultDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private int pending;
	private int running;
	private int stalled;
	private int done;
	private int failed;
	private int doneLast24h;
	private int agentsWorking;
	private List<Agent> agents = new ArrayList<>();
	private List<Item> items = new ArrayList<>();

	public int getPending() {
		return pending;
	}

	public void setPending(int pending) {
		this.pending = pending;
	}

	public int getRunning() {
		return running;
	}

	public void setRunning(int running) {
		this.running = running;
	}

	public int getStalled() {
		return stalled;
	}

	public void setStalled(int stalled) {
		this.stalled = stalled;
	}

	public int getDone() {
		return done;
	}

	public void setDone(int done) {
		this.done = done;
	}

	public int getFailed() {
		return failed;
	}

	public void setFailed(int failed) {
		this.failed = failed;
	}

	public int getDoneLast24h() {
		return doneLast24h;
	}

	public void setDoneLast24h(int doneLast24h) {
		this.doneLast24h = doneLast24h;
	}

	public int getAgentsWorking() {
		return agentsWorking;
	}

	public void setAgentsWorking(int agentsWorking) {
		this.agentsWorking = agentsWorking;
	}

	public List<Agent> getAgents() {
		return agents;
	}

	public void setAgents(List<Agent> agents) {
		this.agents = agents;
	}

	public List<Item> getItems() {
		return items;
	}

	public void setItems(List<Item> items) {
		this.items = items;
	}

	// One agent that holds a running item right now.
	public static class Agent implements Serializable {

		private static final long serialVersionUID = 1L;

		private String name;
		private String itemId;
		private String instruction;
		private String startedAt;
		private long runningSeconds;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getItemId() {
			return itemId;
		}

		public void setItemId(String itemId) {
			this.itemId = itemId;
		}

		public String getInstruction() {
			return instruction;
		}

		public void setInstruction(String instruction) {
			this.instruction = instruction;
		}

		public String getStartedAt() {
			return startedAt;
		}

		public void setStartedAt(String startedAt) {
			this.startedAt = startedAt;
		}

		public long getRunningSeconds() {
			return runningSeconds;
		}

		public void setRunningSeconds(long runningSeconds) {
			this.runningSeconds = runningSeconds;
		}
	}

	// One work item with its state; result and error are cut to a short text.
	public static class Item implements Serializable {

		private static final long serialVersionUID = 1L;

		private String id;
		private String instruction;
		private String requestedBy;
		private String worker;
		private String status;
		private int attempts;
		private String createdAt;
		private String startedAt;
		private String finishedAt;
		private String result;
		private String error;

		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public String getInstruction() {
			return instruction;
		}

		public void setInstruction(String instruction) {
			this.instruction = instruction;
		}

		public String getRequestedBy() {
			return requestedBy;
		}

		public void setRequestedBy(String requestedBy) {
			this.requestedBy = requestedBy;
		}

		public String getWorker() {
			return worker;
		}

		public void setWorker(String worker) {
			this.worker = worker;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public int getAttempts() {
			return attempts;
		}

		public void setAttempts(int attempts) {
			this.attempts = attempts;
		}

		public String getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(String createdAt) {
			this.createdAt = createdAt;
		}

		public String getStartedAt() {
			return startedAt;
		}

		public void setStartedAt(String startedAt) {
			this.startedAt = startedAt;
		}

		public String getFinishedAt() {
			return finishedAt;
		}

		public void setFinishedAt(String finishedAt) {
			this.finishedAt = finishedAt;
		}

		public String getResult() {
			return result;
		}

		public void setResult(String result) {
			this.result = result;
		}

		public String getError() {
			return error;
		}

		public void setError(String error) {
			this.error = error;
		}
	}
}
