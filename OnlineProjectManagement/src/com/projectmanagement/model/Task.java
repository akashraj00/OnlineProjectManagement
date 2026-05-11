package com.projectmanagement.model;

public class Task {
	private int taskId;
    private int projectId;
    private String assignedTo;
    private String startDate;
    private String endDate;
    private String priority;
    private String status;

    public Task(int taskId,
                int projectId,
                String assignedTo,
                String startDate,
                String endDate,
                String priority,
                String status) {

        this.taskId = taskId;
        this.projectId = projectId;
        this.assignedTo = assignedTo;
        this.startDate = startDate;
        this.endDate = endDate;
        this.priority = priority;
        this.status = status;
    }

    public int getTaskId() {
        return taskId;
    }

    public int getProjectId() {
        return projectId;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

}
