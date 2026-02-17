package models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Wishlist {
    private Integer wishlistId;
    private User user;
    private Course course;

    public static Connection getConnection() throws SQLException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException  e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/elpdb", "root", "1234");
    }

    public Integer getWishlistId() {
        return wishlistId;
    }
    public void setWishlistId(Integer wishlistId) {
        this.wishlistId = wishlistId;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
}
