package com.annapurna.taskmanager.features.project;

import java.util.ArrayList;
import java.util.List;

import com.annapurna.taskmanager.dto.Project;
import com.annapurna.taskmanager.dto.Role;
import com.annapurna.taskmanager.dto.User;
import com.annapurna.taskmanager.repository.TaskManagerDB;

public class ProjectModel {
    private ProjectView view;
    private TaskManagerDB db = TaskManagerDB.getInstance();

    public ProjectModel(ProjectView view) {
        this.view = view;
    }

    public boolean loadFreeEmployees() {
        List<User> free = new ArrayList<>();
        for (User user : db.getUsers()) {
            if (user.getRole() == Role.EMPLOYEE && user.getProjectId() == 0) {
                free.add(user);
            }
        }

        if (free.isEmpty()) {
            view.showMessage("No free employees. Ask HR to add one.");
            return false;
        }

        view.showEmployees(free);
        return true;
    }

    public void createProject(String name, String clientIdText,
            String clientName, String managerIdText) {
        int clientId;
        int managerId;
        try {
            clientId = Integer.parseInt(clientIdText);
            managerId = Integer.parseInt(managerIdText);
        } catch (NumberFormatException e) {
            view.showMessage("IDs must be numbers.");
            return;
        }

        if (name.isEmpty() || clientName.isEmpty()) {
            view.showMessage("Names cannot be empty.");
            return;
        }

        User manager = db.findUser(managerId);
        if (manager == null || manager.getRole() != Role.EMPLOYEE || manager.getProjectId() != 0) {
            view.showMessage("Choose an ID from the free employees list.");
            return;
        }

        int projectId = db.getProjects().size() + 1;
        db.getProjects().add(new Project(projectId, name, clientId, clientName, managerId));
        manager.setProjectId(projectId);
        view.showMessage("Project created.");
    }

    public void loadProjects() {
        view.showProjects(db.getProjects());
    }
}