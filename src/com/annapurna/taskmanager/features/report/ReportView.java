package com.annapurna.taskmanager.features.report;

import java.util.Scanner;

public class ReportView {
    private Scanner scanner;
    private ReportModel model;

    public ReportView(Scanner scanner) {
        this.scanner = scanner;
        this.model = new ReportModel(this);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Owner Menu ===");
            System.out.println("1. View project report");
            System.out.println("0. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                model.loadReport();
            } else if (choice.equals("0")) {
                return;
            } else {
                showMessage("Invalid choice.");
            }
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}