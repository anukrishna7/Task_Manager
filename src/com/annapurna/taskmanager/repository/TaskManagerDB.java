package com.annapurna.taskmanager.repository;

import java.util.ArrayList;
import java.util.List;

import com.annapurna.taskmanager.dto.Project;
import com.annapurna.taskmanager.dto.Role;
import com.annapurna.taskmanager.dto.Task;
import com.annapurna.taskmanager.dto.User;

public class TaskManagerDB {
    private static TaskManagerDB instance;

    private List<User> users = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();

    private TaskManagerDB() {
        users.add(new User(1, "Owner", "owner123", Role.OWNER, "Owner"));
        users.add(new User(2, "HR", "hr123", Role.HR, "HR"));
        users.add(new User(101, "Ravi", "1234", Role.MANAGER, "Manager"));
        users.add(new User(102, "Priya", "1234", Role.EMPLOYEE, "Full Stack"));
        users.add(new User(103, "Arun", "1234", Role.EMPLOYEE, "Backend"));
        users.add(new User(104, "Divya", "1234", Role.EMPLOYEE, "Tester"));
        users.add(new User(105, "Karthik", "1234", Role.EMPLOYEE, "Frontend"));
    }

    public static TaskManagerDB getInstance() {
        if (instance == null) {
            instance = new TaskManagerDB();
        }
        return instance;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public User findUser(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public Project findProject(int id) {
        for (Project project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }
}