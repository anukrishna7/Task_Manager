package com.annapurna.taskmanager.features.login;

import com.annapurna.taskmanager.dto.User;
import com.annapurna.taskmanager.repository.TaskManagerDB;
import com.annapurna.taskmanager.dto.Project;

public class LoginModel {
    private LoginView view;

    public LoginModel(LoginView view) {
        this.view = view;
    }

    public void login(String idText, String password) {
        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            view.showError("User ID must be a number.");
            return;
        }

        User user = TaskManagerDB.getInstance().findUser(id);

        if (user == null || !user.getPassword().equals(password)) {
            view.showError("Wrong user ID or password.");
            return;
        }

        view.onLoginSuccess(user);
    }
    public boolean isProjectManager(User user) {
        Project project = TaskManagerDB.getInstance().findProject(user.getProjectId());
        return project != null && project.getProjectManagerId() == user.getId();
    }
}