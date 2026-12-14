package com.annapurna.taskmanager.features.task;

import java.util.List;
import java.util.Scanner;

import com.annapurna.taskmanager.dto.Task;
import com.annapurna.taskmanager.dto.User;
import com.annapurna.taskmanager.dto.Project;

public class TaskView {
    private Scanner scanner;
    private TaskModel model;

    public TaskView(Scanner scanner, User user) {
        this.scanner = scanner;
        this.model = new TaskModel(this, user);
    }

    public void start() {
        boolean lead = model.isTechLead();
        while (true) {
            System.out.println(lead ? "\n=== Tech Lead Menu ===" : "\n=== Employee Menu ===");
            System.out.println(lead ? "1. Assign task" : "1. Update my task");
            System.out.println("2. View tasks");
            System.out.println("3. View teammates");
            System.out.println("0. Logout");

            String choice = read("Choice: ");

            if (choice.equals("1") && lead) {
                assignTask();
            } else if (choice.equals("1")) {
                updateTask();
            } else if (choice.equals("2")) {
                model.loadTasks();
            } else if (choice.equals("3")) {
                model.loadTeam();
            } else if (choice.equals("0")) {
                return;
            } else {
                showMessage("Invalid choice.");
            }
        }
    }

    private void assignTask() {
        if (!model.loadMembers()) {
            return;
        }
        String title = read("Task title: ");
        String memberId = read("Assign to ID: ");
        model.assignTask(title, memberId);
    }

    private void updateTask() {
        if (!model.loadTasks()) {
            return;
        }
        String taskId = read("Task ID: ");
        String status = read("Status (1-To Do, 2-In Progress, 3-Blocked, 4-Done): ");
        String remarks = read("Remarks: ");
        model.updateTask(taskId, status, remarks);
    }

    private String read(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    public void showTasks(List<Task> tasks) {
        System.out.println("\nID | Title | Assigned to | Status | Remarks");
        for (Task t : tasks) {
            System.out.println(t.getId() + " | " + t.getTitle() + " | " + t.getAssignedTo()
                    + " | " + t.getStatus() + " | " + t.getRemarks());
        }
    }

    public void showUsers(List<User> users) {
        System.out.println("\nID | Name | Designation");
        for (User u : users) {
            System.out.println(u.getId() + " | " + u.getName() + " | " + u.getDesignation());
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