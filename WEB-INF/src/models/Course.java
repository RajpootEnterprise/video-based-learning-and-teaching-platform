package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import utils.DatabaseConnection;

public class Course {
    private Integer courseId;
    private String courseName;
    private String thumbnail;
    private String learningOutcomes;
    private String description;
    private String courseTopics;
    private String keyFeatures;
    private String pdf;
    private String certification;
    private String prerequisites;
    private String validityTill;
    private String refundPolicy;
    private Integer price;
    private Integer discount;
    private Integer subscribers;
    private Integer totalClicks;
    private Integer starRank;
    private Integer videos;
    private Integer totalHours;
    private Trainer trainer;
    private Status status;
    private List<CourseTopic> courseTopicsList; // Add a list to store course topics

    public Course() {

    }

    public Course(Integer courseId) {
        this.courseId = courseId;
    }

    public Course(Trainer trainer) {
        this.trainer = trainer;
    }

    public Course(String courseName, String thumbnail, String courseTopics) {
        this.courseName = courseName;
        this.thumbnail = thumbnail;
        this.courseTopics = courseTopics;
    }

    public Course(String courseName, String thumbnail, String learningOutcomes, String description,
            String courseTopics, String keyFeatures, String certification, String prerequisites,
            String validityTill, String refundPolicy, Integer price, Integer discount, Trainer trainer) {
        this.courseName = courseName;
        this.thumbnail = thumbnail;
        this.learningOutcomes = learningOutcomes;
        this.description = description;
        this.courseTopics = courseTopics;
        this.keyFeatures = keyFeatures;
        this.certification = certification;
        this.prerequisites = prerequisites;
        this.validityTill = validityTill;
        this.refundPolicy = refundPolicy;
        this.price = price;
        this.discount = discount;
        this.trainer = trainer;
        System.out.println("Course: " + courseName + " " + thumbnail + " " + learningOutcomes + " " + description + " "
                + courseTopics + " " + keyFeatures + " " + certification + " " + prerequisites + " " + validityTill
                + " "
                + refundPolicy + " " + price + " " + discount + " " + trainer.getTrainerId());
    }

    public Course(Integer courseId, String courseName, String thumbnail, String learningOutcomes, String description,
            String courseTopics, String keyFeatures, String pdf, String certification, String prerequisites,
            String validityTill, String refundPolicy, Integer price, Integer discount, Integer subscribers,
            Integer totalClicks, Integer starRank, Integer videos, Integer totalHours, Trainer trainer, Status status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.thumbnail = thumbnail;
        this.learningOutcomes = learningOutcomes;
        this.description = description;
        this.courseTopics = courseTopics;
        this.keyFeatures = keyFeatures;
        this.pdf = pdf;
        this.certification = certification;
        this.prerequisites = prerequisites;
        this.validityTill = validityTill;
        this.refundPolicy = refundPolicy;
        this.price = price;
        this.discount = discount;
        this.subscribers = subscribers;
        this.totalClicks = totalClicks;
        this.starRank = starRank;
        this.videos = videos;
        this.totalHours = totalHours;
        this.trainer = trainer;
        this.status = status;
    }

    public Course getCourseById() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("SELECT * FROM courses WHERE course_id = ?");
            preparedStatement.setInt(1, courseId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                courseId = resultSet.getInt("course_id");
                courseName = resultSet.getString("course_name");
                thumbnail = resultSet.getString("thumbnail");
                learningOutcomes = resultSet.getString("learning_outcomes");
                description = resultSet.getString("description");
                courseTopics = resultSet.getString("course_topics");
                keyFeatures = resultSet.getString("key_features");
                pdf = resultSet.getString("pdf");
                certification = resultSet.getString("certification");
                prerequisites = resultSet.getString("prerequisites");
                validityTill = resultSet.getString("validity_till");
                refundPolicy = resultSet.getString("refund_policy");
                price = resultSet.getInt("price");
                discount = resultSet.getInt("discount");
                subscribers = resultSet.getInt("subscribers");
                totalClicks = resultSet.getInt("total_clicks");
                starRank = resultSet.getInt("star_rank");
                videos = resultSet.getInt("videos");
                totalHours = resultSet.getInt("total_hours");
                status = new Status(resultSet.getInt("status_id"));
                trainer = new Trainer(resultSet.getInt("trainer_id"));
                return this; // Return the current object with updated values
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Return null if no course is found
    }

    public static Course findById(Trainer trainer, Integer courseId) {
        Trainer trainerObj = trainer;
        if (trainerObj == null) {
            return null; // Return null if trainer is not provided
        }
        if (courseId == null) {
            return null; // Return null if courseId is not set
        }
        Course course = new Course();
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("select * from courses where course_id=? and trainer_id=?");
            preparedStatement.setInt(1, courseId);
            preparedStatement.setInt(2, trainerObj.getTrainerId());
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                course.courseId = resultSet.getInt("course_id");
                course.courseName = resultSet.getString("course_name");
                course.thumbnail = resultSet.getString("thumbnail");
                course.learningOutcomes = resultSet.getString("learning_outcomes");
                course.description = resultSet.getString("description");
                course.courseTopics = resultSet.getString("course_topics");
                course.keyFeatures = resultSet.getString("key_features");
                course.pdf = resultSet.getString("pdf");
                course.certification = resultSet.getString("certification");
                course.prerequisites = resultSet.getString("prerequisites");
                course.validityTill = resultSet.getString("validity_till");
                course.refundPolicy = resultSet.getString("refund_policy");
                course.price = resultSet.getInt("price");
                course.discount = resultSet.getInt("discount");
                course.subscribers = resultSet.getInt("subscribers");
                course.totalClicks = resultSet.getInt("total_clicks");
                course.starRank = resultSet.getInt("star_rank");
                course.videos = resultSet.getInt("videos");
                course.totalHours = resultSet.getInt("total_hours");
                course.status = new Status(resultSet.getInt("status_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return course;
    }

    public ArrayList<Course> getAllCourses(Integer offset) {
        if (offset == null) {
            offset = 0; // Default to 0 if offset is not provided
        } else if (offset < 0) {
            offset = 0; // Ensure offset is non-negative
        }
        ArrayList<Course> list = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("select course_id, course_name, thumbnail, prerequisites, validity_till, price, star_rank, total_hours, trainer_id, status_id from courses limit 50 offset ?");
            preparedStatement.setInt(1, offset);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer courseId = resultSet.getInt("course_id");
                String courseName = resultSet.getString("course_name");
                String thumbnail = resultSet.getString("thumbnail");
                String prerequisites = resultSet.getString("prerequisites");
                String validityTill = resultSet.getString("validity_till");
                Integer price = resultSet.getInt("price");
                Integer starRank = resultSet.getInt("star_rank");
                Integer totalHours = resultSet.getInt("total_hours");
                Trainer trainerObj = new Trainer(resultSet.getInt("trainer_id"));
                Status statusObj = new Status(resultSet.getInt("status_id"));

                list.add(new Course(courseId, courseName, thumbnail, learningOutcomes, description, courseTopics,
                        keyFeatures, pdf, certification, prerequisites, validityTill, refundPolicy, price, discount,
                        subscribers, totalClicks, starRank, videos, totalHours, trainerObj, statusObj));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<Course> collectAllCourses() {
        ArrayList<Course> list = new ArrayList<>();
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("select * from courses where trainer_id=?");
            preparedStatement.setInt(1, trainer.getTrainerId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                courseId = resultSet.getInt("course_id");
                courseName = resultSet.getString("course_name");
                thumbnail = resultSet.getString("thumbnail");
                learningOutcomes = resultSet.getString("learning_outcomes");
                description = resultSet.getString("description");
                courseTopics = resultSet.getString("course_topics");
                keyFeatures = resultSet.getString("key_features");
                pdf = resultSet.getString("pdf");
                certification = resultSet.getString("certification");
                prerequisites = resultSet.getString("prerequisites");
                validityTill = resultSet.getString("validity_till");
                refundPolicy = resultSet.getString("refund_policy");
                price = resultSet.getInt("price");
                discount = resultSet.getInt("discount");
                subscribers = resultSet.getInt("subscribers");
                totalClicks = resultSet.getInt("total_clicks");
                starRank = resultSet.getInt("star_rank");
                videos = resultSet.getInt("videos");
                totalHours = resultSet.getInt("total_hours");
                status = new Status(resultSet.getInt("status_id"));

                list.add(new Course(courseId, courseName, thumbnail, learningOutcomes, description, courseTopics,
                        keyFeatures, pdf, certification, prerequisites, validityTill, refundPolicy, price, discount,
                        subscribers, totalClicks, starRank, videos, totalHours, trainer, status));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Add getter and setter for courseTopicsList
    public List<CourseTopic> getCourseTopicsList() {
        return courseTopicsList;
    }

    public void setCourseTopicsList(List<CourseTopic> courseTopicsList) {
        this.courseTopicsList = courseTopicsList;
    }

    // Method to save course and its modules
    public Integer saveCourse() {
        String query = "INSERT INTO courses (course_name, thumbnail, learning_outcomes, description, course_topics, key_features, certification, prerequisites, validity_till, refund_policy, price, discount, trainer_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, courseName);
            preparedStatement.setString(2, thumbnail);
            preparedStatement.setString(3, learningOutcomes);
            preparedStatement.setString(4, description);
            preparedStatement.setString(5, courseTopics);
            preparedStatement.setString(6, keyFeatures);
            preparedStatement.setString(7, certification);
            preparedStatement.setString(8, prerequisites);
            preparedStatement.setString(9, validityTill);
            preparedStatement.setString(10, refundPolicy);
            preparedStatement.setInt(11, price);
            preparedStatement.setInt(12, discount);
            preparedStatement.setInt(13, trainer.getTrainerId());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                ResultSet result = preparedStatement.getGeneratedKeys();
                if (result.next()) {
                    this.courseId = result.getInt(1);
                    return this.courseId; // Return the generated course ID
                }
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
        return 0; // Return 0 if insertion fails
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public String getLearningOutcomes() {
        return learningOutcomes;
    }

    public void setLearningOutcomes(String learningOutcomes) {
        this.learningOutcomes = learningOutcomes;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCourseTopics() {
        return courseTopics;
    }

    public void setCourseTopics(String courseTopics) {
        this.courseTopics = courseTopics;
    }

    public String getKeyFeatures() {
        return keyFeatures;
    }

    public void setKeyFeatures(String keyFeatures) {
        this.keyFeatures = keyFeatures;
    }

    public String getPdf() {
        return pdf;
    }

    public void setPdf(String pdf) {
        this.pdf = pdf;
    }

    public String getCertification() {
        return certification;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public String getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(String prerequisites) {
        this.prerequisites = prerequisites;
    }

    public String getValidityTill() {
        return validityTill;
    }

    public void setValidityTill(String validityTill) {
        this.validityTill = validityTill;
    }

    public String getRefundPolicy() {
        return refundPolicy;
    }

    public void setRefundPolicy(String refundPolicy) {
        this.refundPolicy = refundPolicy;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public Integer getSubscribers() {
        return subscribers;
    }

    public void setSubscribers(Integer subscribers) {
        this.subscribers = subscribers;
    }

    public Integer getTotalClicks() {
        return totalClicks;
    }

    public void setTotalClicks(Integer totalClicks) {
        this.totalClicks = totalClicks;
    }

    public Integer getStarRank() {
        return starRank;
    }

    public void setStarRank(Integer starRank) {
        this.starRank = starRank;
    }

    public Integer getVideos() {
        return videos;
    }

    public void setVideos(Integer videos) {
        this.videos = videos;
    }

    public Integer getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(Integer totalHours) {
        this.totalHours = totalHours;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

}
