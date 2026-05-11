package com.projectmanagement.service;
import java.util.ArrayList;

import com.projectmanagement.model.User;
public class UserService {
	ArrayList<User> userList = new ArrayList<>();

    // ADD USER
    public void addUser(User u) {

        userList.add(u);
    }

    // VIEW USERS
    public void viewUsers() {

        System.out.println("\n===== USER LIST =====");

        if(userList.isEmpty()) {

            System.out.println("No Users Available");

        } else {

            for(User u : userList) {

                System.out.println("--------------------------------");

                System.out.println("User ID   : "
                        + u.getUserId());

                System.out.println("Username  : "
                        + u.getUsername());

                System.out.println("Role      : "
                        + u.getRole());

                System.out.println("Email     : "
                        + u.getEmail());
            }
        }
    }


}
