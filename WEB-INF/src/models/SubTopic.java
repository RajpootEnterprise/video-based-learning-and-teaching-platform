package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import utils.DatabaseConnection;

public class SubTopic {
    private Integer subTopicId;
    private String title;
    private boolean preview;
    private String video;
    private String duration;
    private CourseTopic courseTopic;

    public SubTopic() {
        // Default constructor
    }

    public SubTopic(CourseTopic courseTopic) {
        this.courseTopic = courseTopic;
    }

    // Constructor
    public SubTopic(String title, String video, CourseTopic courseTopic) {
        this.title = title;
        this.video = video;
        this.courseTopic = courseTopic;
    }

    public Integer getSubTopicId() {
        return subTopicId;
    }
    public void setSubTopicId(Integer subTopicId) {
        this.subTopicId = subTopicId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public boolean isPreview() {
        return preview;
    }
    public void setPreview(boolean preview) {
        this.preview = preview;
    }
    public String getVideo() {
        return video;
    }
    public void setVideo(String video) {
        this.video = video;
    }
    public String getDuration() {
        return duration;
    }
    public void setDuration(String duration) {
        this.duration = duration;
    }
    public CourseTopic getcourseTopic() {
        return courseTopic;
    }
    public void setcourseTopic(CourseTopic courseTopic) {
        this.courseTopic = courseTopic;
    }

    public ArrayList<SubTopic> getSubTopics() {
        ArrayList<SubTopic> subTopics = new ArrayList<>();
        String query = "SELECT * FROM sub_topics WHERE course_topic_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, this.courseTopic.getCourseTopicId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                SubTopic subTopic = new SubTopic();
                subTopic.setSubTopicId(rs.getInt("sub_topic_id"));
                subTopic.setTitle(rs.getString("title"));
                subTopic.setVideo(rs.getString("video"));
                subTopic.setDuration(rs.getString("duration"));
                subTopic.setPreview(rs.getBoolean("preview"));
                subTopic.setcourseTopic(this.courseTopic); // Set the parent CourseTopic
                subTopics.add(subTopic);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return subTopics;
    }

    // Save method
    public int saveSubTopic() {
        int result = 0;
        String query = "INSERT INTO sub_topics (title, video, course_topic_id) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, this.title);
            stmt.setString(2, this.video);
            stmt.setInt(3, this.courseTopic.getCourseTopicId());

            result = stmt.executeUpdate();

            if (result > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        result = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}