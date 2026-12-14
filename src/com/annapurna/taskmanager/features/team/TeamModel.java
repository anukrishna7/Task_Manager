package com.annapurna.taskmanager.features.team;

import java.util.ArrayList;
import java.util.List;

import com.annapurna.taskmanager.dto.Project;
import com.annapurna.taskmanager.dto.Role;
import com.annapurna.taskmanager.dto.User;
import com.annapurna.taskmanager.repository.TaskManagerDB;

public class TeamModel {
    private TeamView view;
    private TaskManagerDB db = TaskManagerDB.getInstance();
    private Project project;

    public TeamModel(TeamView view, User projectManager) {
        this.view = view;
        this.project = db.findProject(projectManager.getProjectId());
    }

    public boolean canSelectTechLead() {
        if (project.getTechLeadId() != 0) {
            view.showMessage("Tech Lead is already selected.");
            return false;
        }
        return true;
    }

    public boolean loadFreeEmployees() {
        List<User> free = new ArrayList<>();
        for (User user : db.getUsers()) {
            if (isFree(user)) {
                free.add(user);
            }
        }
        if (free.isEmpty()) {
            view.showMessage("No free employees.");
            return false;
        }
        view.showUsers("Free employees", free);
        return true;
    }

    public void selectTechLead(String idText) {
        User user = findFreeEmployee(idText);
        if (user != null) {
            user.setProjectId(project.getId());
            project.setTechLeadId(user.getId());
            view.showMessage("Tech Lead selected.");
        }
    }

    public void addMember(String idText) {
        User user = findFreeEmployee(idText);
        if (user != null) {
            user.setProjectId(project.getId());
            project.getMemberIds().add(user.getId());
            view.showMessage("Member added.");
        }
    }

    public void loadTeam() {
        List<User> team = new ArrayList<>();
        for (User user : db.getUsers()) {
            if (user.getProjectId() == project.getId()) {
                team.add(user);
            }
        }
        view.showTeam(project, team);
    }

    private boolean isFree(User user) {
        return user.getRole() == Role.EMPLOYEE && user.getProjectId() == 0;
    }

    private User findFreeEmployee(String idText) {
        try {
            User user = db.findUser(Integer.parseInt(idText));
            if (user != null && isFree(user)) {
                return user;
            }
        } catch (NumberFormatException e) {
            // handled by the message below
        }
        view.showMessage("Choose an ID from the free employees list.");
        return null;
    }
}