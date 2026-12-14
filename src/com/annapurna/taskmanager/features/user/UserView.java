package com.annapurna.taskmanager.features.user;

import java.util.List;
import java.util.Scanner;

import com.annapurna.taskmanager.dto.User;

public class UserView {
    private Scanner scanner;
    private UserModel model;

    public UserView(Scanner scanner) {
        this.scanner = scanner;
        this.model = new UserModel(this);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== HR Menu ===");
            System.out.println("1. Add employee");
            System.out.println("2. View all users");
            System.out.println("0. Logout");

            String choice = read("Choice: ");

            if (choice.equals("1")) {
                addUser();
            } else if (choice.equals("2")) {
                model.loadUsers();
            } else if (choice.equals("0")) {
                return;
            } else {
                showMessage("Invalid choice.");
            }
        }
    }

    private void addUser() {
        String id = read("ID: ");
        String name = read("Name: ");
        String password = read("Password: ");
        String role = read("Role (1-Manager, 2-Employee): ");
        String designation = "Manager";

        if (role.equals("2")) {
            designation = read("Designation (e.g. Tester, Backend): ");
        }

        model.addUser(id, name, password, role, designation);
    }

    private String read(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    public void showUsers(List<User> users) {
        System.out.println("\nID | Name | Role | Designation");
        for (User user : users) {
            System.out.println(user.getId() + " | " + user.getName() + " | "
                    + user.getRole() + " | " + user.getDesignation());
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}