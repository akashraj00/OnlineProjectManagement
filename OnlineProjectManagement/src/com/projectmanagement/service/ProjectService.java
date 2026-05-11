package com.projectmanagement.service;
import java.util.ArrayList;
import com.projectmanagement.model.Project;
public class ProjectService {
	 ArrayList<Project> projectList = new ArrayList<>();

	    // ADD PROJECT
	    public void createProject(Project p) {

	        projectList.add(p);
	    }

	    // VIEW PROJECTS
	    public void viewProjects() {

	        System.out.println("\n===== PROJECT LIST =====");

	        if(projectList.isEmpty()) {

	            System.out.println("No Projects Available");

	        } else {

	            for(Project p : projectList) {

	                System.out.println("--------------------------------");

	                System.out.println("Project ID     : "
	                        + p.getProjectId());

	                System.out.println("Project Name   : "
	                        + p.getProjectName());

	                System.out.println("Description    : "
	                        + p.getDescription());

	                System.out.println("Start Date     : "
	                        + p.getStartDate());

	                System.out.println("End Date       : "
	                        + p.getEndDate());

	                
	            }
	        }
	    }

}
