package com.projectmanagement.service;
import java.util.ArrayList;

import com.projectmanagement.model.Task;
public class TaskService {
	 ArrayList<Task> taskList = new ArrayList<>();

	    // ADD TASK
	    public void createTask(Task t) {

	        taskList.add(t);
	    }

	    // VIEW TASKS
	    public void viewTasks() {

	        System.out.println("\n===== TASK LIST =====");

	        if(taskList.isEmpty()) {

	            System.out.println("No Tasks Available");

	        } else {

	            for(Task t : taskList) {

	                System.out.println("--------------------------------");

	                System.out.println("Task ID      : "
	                        + t.getTaskId());

	                System.out.println("Project ID   : "
	                        + t.getProjectId());

	                System.out.println("Assigned To  : "
	                        + t.getAssignedTo());

	                System.out.println("Start Date   : "
	                        + t.getStartDate());

	                System.out.println("End Date     : "
	                        + t.getEndDate());

	                System.out.println("Priority     : "
	                        + t.getPriority());

	                System.out.println("Status       : "
	                        + t.getStatus());
	            }
	        }
	    }

}
