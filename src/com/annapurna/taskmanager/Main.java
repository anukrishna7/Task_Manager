package com.annapurna.taskmanager;

import java.util.Scanner;

import com.annapurna.taskmanager.features.login.LoginView;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new LoginView(scanner).start();
        scanner.close();
    }
}