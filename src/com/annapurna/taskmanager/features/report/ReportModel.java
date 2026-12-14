package com.annapurna.taskmanager.features.report;

import com.annapurna.taskmanager.dto.Project;
import com.annapurna.taskmanager.dto.Status;
import com.annapurna.taskmanager.dto.Task;
import com.annapurna.taskmanager.repository.TaskManagerDB;

public class ReportModel {
    private ReportView view;
    private TaskManagerDB db = TaskManagerDB.getInstance();

    public ReportModel(ReportView view) {
        this.view = view;
    }

    public void loadReport() {
        if (db.getProjects().isEmpty()) {
            view.showMessage("No projects yet.");
            return;
        }

        for (Project project : db.getProjects()) {
            int total = 0;
            int done = 0;
            int blocked = 0;

            for (Task task : db.getTasks()) {
                if (task.getProjectId() == project.getId()) {
                    total++;
                    if (task.getStatus() == Status.DONE) {
                        done++;
                    } else if (task.getStatus() == Status.BLOCKED) {
                        blocked++;
                    }
                }
            }

            String health;
            if (total == 0) {
                health = "Not Started";
            } else if (done == total) {
                health = "Completed";
            } else if (blocked > 0) {
                health = "At Risk (" + blocked + " blocked)";
            } else {
                health = "On Track";
            }
            int progress = total == 0 ? 0 : done * 100 / total;

            view.showMessage("\nProject : " + project.getName());
            view.showMessage("Client  : " + project.getClientName());
            view.showMessage("Tasks   : " + done + " of " + total + " done (" + progress + "%)");
            view.showMessage("Health  : " + health);
        }
    }
}