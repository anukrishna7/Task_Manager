package com.annapurna.taskmanager.dto;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private int id;
    private String name;
    private int clientId;
    private String clientName;
    private int projectManagerId;
    private int techLeadId;
    private List<Integer> memberIds = new ArrayList<>();

    public Project(int id, String name, int clientId, String clientName, int projectManagerId) {
        this.id = id;
        this.name = name;
        this.clientId = clientId;
        this.clientName = clientName;
        this.projectManagerId = projectManagerId;
    }
    public String getRoleOf(int userId) {
        if (userId == projectManagerId) {
            return "Project Manager";
        }
        if (userId == techLeadId) {
            return "Tech Lead";
        }
        return "Team Member";
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getClientId() {
		return clientId;
	}

	public void setClientId(int clientId) {
		this.clientId = clientId;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public int getProjectManagerId() {
		return projectManagerId;
	}

	public void setProjectManagerId(int projectManagerId) {
		this.projectManagerId = projectManagerId;
	}

	public int getTechLeadId() {
		return techLeadId;
	}

	public void setTechLeadId(int techLeadId) {
		this.techLeadId = techLeadId;
	}

	public List<Integer> getMemberIds() {
		return memberIds;
	}

	public void setMemberIds(List<Integer> memberIds) {
		this.memberIds = memberIds;
	}
}
