package com.annapurna.taskmanager.features.login;

import java.util.Scanner;
import com.annapurna.taskmanager.dto.Role;
import com.annapurna.taskmanager.features.user.UserView;
import com.annapurna.taskmanager.features.project.ProjectView;
import com.annapurna.taskmanager.features.team.TeamView;
import com.annapurna.taskmanager.features.task.TaskView;
import com.annapurna.taskmanager.features.report.ReportView;

import com.annapurna.taskmanager.dto.User;

public class LoginView {
    private Scanner scanner;
    private LoginModel model;

    public LoginView(Scanner scanner) {
        this.scanner = scanner;
        this.model = new LoginModel(this);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Task Manager Login ===");
            System.out.print("User ID (0 to exit): ");
            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                System.out.println("Goodbye!");
                return;
            }

            System.out.print("Password: ");
            String password = scanner.nextLine();

            model.login(input, password);
        }
    }

    public void onLoginSuccess(User user) {
        System.out.println("Welcome " + user.getName() + " (" + user.getRole() + ")");

        if (user.getRole() == Role.HR) {
            new UserView(scanner).start();
        } else if (user.getRole() == Role.MANAGER) {
            new ProjectView(scanner).start();
        } else if (user.getRole() == Role.EMPLOYEE) {
            if (user.getProjectId() == 0) {
                System.out.println("You are not in a project yet.");
            } else if (model.isProjectManager(user)) {
                new TeamView(scanner, user).start();
            } else {
                new TaskView(scanner, user).start();
            }
        }else if (user.getRole() == Role.OWNER) {
            new ReportView(scanner).start();
        }
    }

    public void showError(String message) {
        System.out.println(message);
    }
}