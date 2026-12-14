package com.annapurna.taskmanager.features.team;

import java.util.List;
import java.util.Scanner;
import com.annapurna.taskmanager.dto.Project;

import com.annapurna.taskmanager.dto.User;

public class TeamView {
    private Scanner scanner;
    private TeamModel model;

    public TeamView(Scanner scanner, User projectManager) {
        this.scanner = scanner;
        this.model = new TeamModel(this, projectManager);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Project Manager Menu ===");
            System.out.println("1. Select Tech Lead");
            System.out.println("2. Add team member");
            System.out.println("3. View team");
            System.out.println("0. Logout");

            String choice = read("Choice: ");

            if (choice.equals("1")) {
                if (model.canSelectTechLead() && model.loadFreeEmployees()) {
                    model.selectTechLead(read("Tech Lead ID: "));
                }
            } else if (choice.equals("2")) {
                if (model.loadFreeEmployees()) {
                    model.addMember(read("Member ID: "));
                }
            } else if (choice.equals("3")) {
                model.loadTeam();
            } else if (choice.equals("0")) {
                return;
            } else {
                showMessage("Invalid choice.");
            }
        }
    }

    private String read(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    public void showUsers(String title, List<User> users) {
        System.out.println("\n" + title);
        for (User user : users) {
            System.out.println(user.getId() + " | " + user.getName() + " | " + user.getDesignation());
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
    public void showTeam(Project project, List<User> team) {
        System.out.println("\nTeam of " + project.getName());
        System.out.println("ID | Name | Designation | Project Role");
        for (User u : team) {
            System.out.println(u.getId() + " | " + u.getName() + " | "
                    + u.getDesignation() + " | " + project.getRoleOf(u.getId()));
        }
    }
}