package com.annapurna.taskmanager.features.task;

import java.util.ArrayList;
import java.util.List;

import com.annapurna.taskmanager.dto.Project;
import com.annapurna.taskmanager.dto.Status;
import com.annapurna.taskmanager.dto.Task;
import com.annapurna.taskmanager.dto.User;
import com.annapurna.taskmanager.repository.TaskManagerDB;

public class TaskModel {
    private TaskView view;
    private User user;
    private Project project;
    private TaskManagerDB db = TaskManagerDB.getInstance();

    public TaskModel(TaskView view, User user) {
        this.view = view;
        this.user = user;
        this.project = db.findProject(user.getProjectId());
    }

    public boolean isTechLead() {
        return project.getTechLeadId() == user.getId();
    }

    public boolean loadMembers() {
        List<User> members = new ArrayList<>();
        for (int id : project.getMemberIds()) {
            members.add(db.findUser(id));
        }
        if (members.isEmpty()) {
            view.showMessage("No team members yet.");
            return false;
        }
        view.showUsers(members);
        return true;
    }

    public void assignTask(String title, String memberIdText) {
        int memberId = toNumber(memberIdText);
        if (title.isEmpty() || !project.getMemberIds().contains(memberId)) {
            view.showMessage("Enter a title and a valid member ID.");
            return;
        }
        int taskId = db.getTasks().size() + 1;
        db.getTasks().add(new Task(taskId, project.getId(), title, memberId));
        view.showMessage("Task assigned.");
    }

    public boolean loadTasks() {
        List<Task> list = new ArrayList<>();
        for (Task task : db.getTasks()) {
            boolean sameProject = task.getProjectId() == project.getId();
            if (sameProject && (isTechLead() || task.getAssignedTo() == user.getId())) {
                list.add(task);
            }
        }
        if (list.isEmpty()) {
            view.showMessage("No tasks yet.");
            return false;
        }
        view.showTasks(list);
        return true;
    }

    public void updateTask(String taskIdText, String statusChoice, String remarks) {
        int taskId = toNumber(taskIdText);
        int choice = toNumber(statusChoice);
        if (choice < 1 || choice > 4) {
            view.showMessage("Invalid status.");
            return;
        }
        for (Task task : db.getTasks()) {
            if (task.getId() == taskId && task.getAssignedTo() == user.getId()) {
                task.setStatus(Status.values()[choice - 1]);
                task.setRemarks(remarks);
                view.showMessage("Task updated.");
                return;
            }
        }
        view.showMessage("Task not found in your list.");
    }

    public void loadTeam() {
        List<User> team = new ArrayList<>();
        for (User u : db.getUsers()) {
            if (u.getProjectId() == project.getId()) {
                team.add(u);
            }
        }
        view.showTeam(project, team);
    }

    private int toNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}