package com.annapurna.taskmanager.features.project;

import java.util.List;
import java.util.Scanner;

import com.annapurna.taskmanager.dto.Project;
import com.annapurna.taskmanager.dto.User;

public class ProjectView {
    private Scanner scanner;
    private ProjectModel model;

    public ProjectView(Scanner scanner) {
        this.scanner = scanner;
        this.model = new ProjectModel(this);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Manager Menu ===");
            System.out.println("1. Create project");
            System.out.println("2. View projects");
            System.out.println("0. Logout");

            String choice = read("Choice: ");

            if (choice.equals("1")) {
                createProject();
            } else if (choice.equals("2")) {
                model.loadProjects();
            } else if (choice.equals("0")) {
                return;
            } else {
                showMessage("Invalid choice.");
            }
        }
    }

    private void createProject() {
        if (!model.loadFreeEmployees()) {
            return;
        }
        String name = read("Project name: ");
        String clientId = read("Client ID: ");
        String clientName = read("Client name: ");
        String managerId = read("Project Manager ID: ");

        model.createProject(name, clientId, clientName, managerId);
    }

    private String read(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    public void showEmployees(List<User> employees) {
        System.out.println("\nFree employees (ID | Name | Designation)");
        for (User user : employees) {
            System.out.println(user.getId() + " | " + user.getName() + " | " + user.getDesignation());
        }
    }

    public void showProjects(List<Project> projects) {
        if (projects.isEmpty()) {
            showMessage("No projects yet.");
        }
        for (Project p : projects) {
            System.out.println(p.getId() + " | " + p.getName() + " | Client: " + p.getClientName()
                    + " | PM ID: " + p.getProjectManagerId());
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}