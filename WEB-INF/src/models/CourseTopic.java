package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import utils.DatabaseConnection;

public class CourseTopic {
    private Integer courseTopicId;
    private String topicName;
    private boolean preview;
    private int videos;
    private int totalHours;
    private Course course;
    private List<SubTopic> subTopicsList; // Add a list to store sub-topics

    // Constructor
    public CourseTopic(String topicName, Course course) {
        this.topicName = topicName;
        this.course = course;
    }
    
    public CourseTopic(Course course) {
        this.course = course;
    }

    public Integer getCourseTopicId() {
        return courseTopicId;
    }
    public void setCourseTopicId(Integer courseTopicId) {
        this.courseTopicId = courseTopicId;
    }
    public String getTopicName() {
        return topicName;
    }
    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }
    public boolean isPreview() {
        return preview;
    }
    public void setPreview(boolean preview) {
        this.preview = preview;
    }
    public int getVideos() {
        return videos;
    }
    public void setVideos(int videos) {
        this.videos = videos;
    }
    public int getTotalHours() {
        return totalHours;
    }
    public void setTotalHours(int totalHours) {
        this.totalHours = totalHours;
    }
    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }

    // Add getter and setter for subTopicsList
    public List<SubTopic> getSubTopicsList() {
        return subTopicsList;
    }

    public void setSubTopicsList(List<SubTopic> subTopicsList) {
        this.subTopicsList = subTopicsList;
    }

    public ArrayList<CourseTopic> getCourseTopics() {
        ArrayList<CourseTopic> courseTopics = new ArrayList<>();
        String query = "SELECT * FROM course_topics WHERE course_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            // Set the course ID parameter
            statement.setInt(1, this.course.getCourseId());
            ResultSet resultSet = statement.executeQuery();

            // Iterate through the result set and populate the courseTopics list
            while (resultSet.next()) {
                CourseTopic topic = new CourseTopic(this.course);
                topic.setCourseTopicId(resultSet.getInt("course_topic_id"));
                topic.setTopicName(resultSet.getString("topic_name"));
                topic.setPreview(resultSet.getBoolean("preview"));
                topic.setVideos(resultSet.getInt("videos"));
                topic.setTotalHours(resultSet.getInt("total_hours"));

                // Add the topic to the list
                courseTopics.add(topic);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return courseTopics;
    }

    // Save method
    public Integer saveCourseTopic() {
        String checkQuery = "SELECT course_topic_id FROM course_topics WHERE topic_name = ? AND course_id = ?";
        String insertQuery = "INSERT INTO course_topics (topic_name, course_id) VALUES (?, ?)";
        Connection connection = DatabaseConnection.getConnection();
        try {
            // Check if the topic already exists
            PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
            checkStmt.setString(1, topicName);
            checkStmt.setInt(2, course.getCourseId());
            ResultSet resultSet = checkStmt.executeQuery();
            if (resultSet.next()) {
                // If the topic exists, return its ID
                this.courseTopicId = resultSet.getInt("course_topic_id");
                return this.courseTopicId;
            }

            // Insert the new topic if it doesn't exist
            PreparedStatement insertStmt = connection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS);
            insertStmt.setString(1, topicName);
            insertStmt.setInt(2, course.getCourseId());
            int affectedRows = insertStmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet result = insertStmt.getGeneratedKeys();
                if (result.next()) {
                    this.courseTopicId = result.getInt(1);
                    return this.courseTopicId;
                }
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
        return 0; // Return 0 if insertion fails
    }
}
