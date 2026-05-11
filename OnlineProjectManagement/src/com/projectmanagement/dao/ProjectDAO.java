package com.projectmanagement.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.projectmanagement.model.Project;
import com.projectmanagement.util.DBConnection;
public class ProjectDAO {
	public void addProject(Project p) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO projects VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, p.getProjectId());
            ps.setString(2, p.getProjectName());
            ps.setString(3, p.getDescription());
            ps.setString(4, p.getStartDate());
            ps.setString(5, p.getEndDate());
     

            ps.executeUpdate();

            System.out.println("Project Added");

        } catch(Exception e) {

            System.out.println(e);
        }
    }
	

}
