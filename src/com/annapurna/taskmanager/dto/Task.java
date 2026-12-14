package com.annapurna.taskmanager.dto;

public class Task {
    private int id;
    private int projectId;
    private String title;
    private int assignedTo;
    private Status status = Status.TODO;
    private String remarks = "";

    public Task(int id, int projectId, String title, int assignedTo) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.assignedTo = assignedTo;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(int assignedTo) {
		this.assignedTo = assignedTo;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
