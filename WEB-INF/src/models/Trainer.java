package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import utils.DatabaseConnection;

public class Trainer {
    private Integer trainerId;
    private String experience;
    private String skills;
    private Integer launchedCourses;
    private String profession;
    private String education;
    private User user;

    public Trainer() {

    }

    public Trainer(Integer trainerId) {
        this.trainerId = trainerId;
    }

    public Trainer(User user) {
        this.user = user;
    }

    public Trainer(String experience, String profession) {
        this.experience = experience;
        this.profession = profession;
    }

    public Trainer getTrainerById() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from trainers where trainer_id=?");
            preparedStatement.setInt(1, trainerId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                experience = resultSet.getString("experience");
                launchedCourses = resultSet.getInt("launched_courses");
                profession = resultSet.getString("profession");
                education = resultSet.getString("education");
                skills = resultSet.getString("skills");
                return this;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean initialize() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from trainers where user_id=?");
            preparedStatement.setInt(1, user.getUserId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                trainerId = resultSet.getInt("trainer_id");
                experience = resultSet.getString("experience");
                launchedCourses = resultSet.getInt("launched_courses");
                profession = resultSet.getString("profession");
                education = resultSet.getString("education");
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean signupTrainer() {
        if (user == null || user.getUserId() == null) {
            System.out.println("User is null or user ID is missing!");
            return false;
        }
    
        String insertQuery = "INSERT INTO trainers (experience, profession, user_id) VALUES (?, ?, ?)";
        String selectQuery = "SELECT trainer_id, education, launched_courses, skills FROM trainers WHERE user_id = ?";
    
        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement insertStmt = connection.prepareStatement(insertQuery);
            PreparedStatement selectStmt = connection.prepareStatement(selectQuery)
        ) {
            // Insert Trainer Record
            insertStmt.setString(1, experience);
            insertStmt.setString(2, profession);
            insertStmt.setInt(3, user.getUserId());
    
            int result = insertStmt.executeUpdate();
            if (result != 1) {
                return false; // Insert failed
            }
    
            // Retrieve Trainer Details
            selectStmt.setInt(1, user.getUserId());
            try (ResultSet resultSet = selectStmt.executeQuery()) {
                if (resultSet.next()) {
                    trainerId = resultSet.getInt("trainer_id"); // Ensure column name is correct
                    education = resultSet.getString("education");
                    launchedCourses = resultSet.getInt("launched_courses");
                    skills = resultSet.getString("skills");
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    

    public Integer getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Integer trainerId) {
        this.trainerId = trainerId;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public Integer getLaunchedCourses() {
        return launchedCourses;
    }

    public void setLaunchedCourses(Integer launchedCourses) {
        this.launchedCourses = launchedCourses;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
