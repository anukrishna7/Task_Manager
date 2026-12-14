package com.annapurna.taskmanager.features.user;

import com.annapurna.taskmanager.dto.Role;
import com.annapurna.taskmanager.dto.User;
import com.annapurna.taskmanager.repository.TaskManagerDB;

public class UserModel {
    private UserView view;

    public UserModel(UserView view) {
        this.view = view;
    }

    public void addUser(String idText, String name, String password,
            String roleChoice, String designation) {
        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            view.showMessage("ID must be a number.");
            return;
        }

        if (id <= 0 || TaskManagerDB.getInstance().findUser(id) != null) {
            view.showMessage("ID is invalid or already used.");
            return;
        }

        if (name.isEmpty() || password.isEmpty() || designation.isEmpty()) {
            view.showMessage("Fields cannot be empty.");
            return;
        }

        Role role;
        if (roleChoice.equals("1")) {
            role = Role.MANAGER;
        } else if (roleChoice.equals("2")) {
            role = Role.EMPLOYEE;
        } else {
            view.showMessage("Invalid role.");
            return;
        }

        TaskManagerDB.getInstance().getUsers()
                .add(new User(id, name, password, role, designation));
        view.showMessage("User added.");
    }

    public void loadUsers() {
        view.showUsers(TaskManagerDB.getInstance().getUsers());
    }
}