package com.annapurna.taskmanager.dto;

public class User {
    private int id;
    private String name;
    private String password;
    private Role role;
    private String designation;
    private int projectId; // 0 means no project

    public User(int id, String name, String password, Role role, String designation) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.role = role;
        this.designation = designation;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
}
