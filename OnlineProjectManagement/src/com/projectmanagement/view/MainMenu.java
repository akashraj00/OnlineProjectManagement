package com.projectmanagement.view;
import java.util.Scanner;

import com.projectmanagement.model.Project;
import com.projectmanagement.model.Task;
import com.projectmanagement.model.User;
import com.projectmanagement.service.ProjectService;
import com.projectmanagement.service.TaskService;
import com.projectmanagement.service.UserService;
public class MainMenu {
	public static void menu() {

        Scanner sc = new Scanner(System.in);

        ProjectService projectService = new ProjectService();
        TaskService taskService = new TaskService();
        UserService userService = new UserService();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" ONLINE PROJECT MANAGEMENT SYSTEM ");
            System.out.println("=================================");

            System.out.println("1. Add User");
            System.out.println("2. Add Project");
            System.out.println("3. Add Task");
            System.out.println("4. View Users");
            System.out.println("5. View Projects");
            System.out.println("6. View Tasks");
            System.out.println("7. Generate Report");
            System.out.println("8. Upload File");
            System.out.println("9. Schedule Meeting");
            System.out.println("10. Send Email Alert");
            System.out.println("11. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice) {

                // =========================
                // ADD USER
                // =========================

                case 1:

                    sc.nextLine();

                    System.out.print("Enter User ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Username: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String pass = sc.nextLine();

                    System.out.print("Enter Role: ");
                    String role = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    User u = new User(
                            uid,
                            uname,
                            pass,
                            role,
                            email);

                    userService.addUser(u);

                    System.out.println("User Added Successfully");

                    break;

                // =========================
                // ADD PROJECT
                // =========================

                case 2:

                    sc.nextLine();

                    System.out.print("Enter Project ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Project Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Start Date: ");
                    String start = sc.nextLine();

                    System.out.print("Enter End Date: ");
                    String end = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    Project p = new Project(
                            pid,
                            pname,
                            desc,
                            start,
                            end);

                    projectService.createProject(p);

                    System.out.println("Project Added Successfully");

                    break;

                // =========================
                // ADD TASK
                // =========================

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Task ID: ");
                    int tid = sc.nextInt();

                    System.out.print("Enter Project ID: ");
                    int projid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Assigned To: ");
                    String assigned = sc.nextLine();

                    System.out.print("Start Date: ");
                    String tstart = sc.nextLine();

                    System.out.print("End Date: ");
                    String tend = sc.nextLine();

                    System.out.print("Priority: ");
                    String priority = sc.nextLine();

                    System.out.print("Status: ");
                    String tstatus = sc.nextLine();

                    Task t = new Task(
                            tid,
                            projid,
                            assigned,
                            tstart,
                            tend,
                            priority,
                            tstatus);

                    taskService.createTask(t);

                    System.out.println("Task Added Successfully");

                    break;

                // =========================
                // VIEW USERS
                // =========================

                case 4:

                    userService.viewUsers();

                    break;

                // =========================
                // VIEW PROJECTS
                // =========================

                case 5:

                    projectService.viewProjects();

                    break;

                // =========================
                // VIEW TASKS
                // =========================

                case 6:

                    taskService.viewTasks();

                    break;

                // =========================
                // GENERATE REPORT
                // =========================

                case 7:

                    System.out.println("\n===== PROJECT REPORT =====");

                    projectService.viewProjects();
                    taskService.viewTasks();

                    System.out.println("Report Generated Successfully");

                    break;

                // =========================
                // FILE UPLOAD
                // =========================

                case 8:

                    sc.nextLine();

                    System.out.print("Enter File Name: ");

                    String fileName = sc.nextLine();

                    System.out.println(
                            fileName +
                            " Uploaded Successfully");

                    break;

                // =========================
                // SCHEDULE MEETING
                // =========================

                case 9:

                    sc.nextLine();

                    System.out.print("Enter Meeting Date: ");
                    String meetingDate = sc.nextLine();

                    System.out.print("Enter Agenda: ");
                    String agenda = sc.nextLine();

                    System.out.println(
                            "Meeting Scheduled on "
                            + meetingDate);

                    break;

                // =========================
                // EMAIL ALERT
                // =========================

                case 10:

                    sc.nextLine();

                    System.out.print("Enter Email Message: ");

                    String message = sc.nextLine();

                    System.out.println(
                            "Email Alert Sent Successfully");

                    System.out.println("Message: " + message);

                    break;

                // =========================
                // EXIT
                // =========================

                case 11:

                    System.out.println(
                            "Thank You for Using System");

                    break;

                // =========================
                // DEFAULT
                // =========================

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 11);

        sc.close();
    }

}
