package models;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import utils.DatabaseConnection;

public class User {
    private Integer userId;
    private String name;
    private String email;
    private String phone;
    private String password;
    private String aboutMe;
    private String profilePic;
    private Date dob;
    private String gender;
    private Timestamp createdOn;
    private Status status;
    private Country country;
    private UserType userType;

    public User() {

    }

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public User(String name, String email, String password) {
        this(email, password);
        this.name = name;
    }

    public boolean updateUserType() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("update users set user_type_id=? where email=?");
            preparedStatement.setInt(1, userType.getUserTypeId());
            preparedStatement.setString(2, email);
            if (preparedStatement.executeUpdate() > 0) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public Boolean signinUser() {

        Connection connection = DatabaseConnection.getConnection();
        if (connection != null) {
            try {
                PreparedStatement preparedStatement = connection
                        .prepareStatement("select * from users where email=? and password=?");
                preparedStatement.setString(1, email);
                preparedStatement.setString(2, password);
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    userId = resultSet.getInt("user_id");
                    name = resultSet.getString("name");
                    phone = resultSet.getString("phone");
                    aboutMe = resultSet.getString("about_me");
                    profilePic = resultSet.getString("profile_pic");
                    dob = resultSet.getDate("dob");
                    gender = resultSet.getString("gender");
                    createdOn = resultSet.getTimestamp("created_on");
                    status = new Status(resultSet.getInt("status_id"));
                    country = new Country(resultSet.getInt("country_id"));
                    userType = new UserType(resultSet.getInt("user_type_id"));

                    return true;
                }
            } catch (SQLException e) {
                e.getErrorCode();
            }
        }

        return false;
    }

    public Boolean signupUser() {
        Connection connection = DatabaseConnection.getConnection();

        if (connection != null) {
            try {
                PreparedStatement preparedStatement = connection
                        .prepareStatement("insert into users(name, email, password, user_type_id) value(?, ?, ?, ?)");
                preparedStatement.setString(1, name);
                preparedStatement.setString(2, email);
                preparedStatement.setString(3, password);
                preparedStatement.setInt(4, userType.getUserTypeId());
                int reslt = preparedStatement.executeUpdate();
                if (reslt == 1) {
                    preparedStatement = connection.prepareStatement("select * from users where email=?");
                    preparedStatement.setString(1, email);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    if (resultSet.next()) {
                        userId = resultSet.getInt("user_id");
                        phone = resultSet.getString("phone");
                        aboutMe = resultSet.getString("about_me");
                        profilePic = resultSet.getString("profile_pic");
                        dob = resultSet.getDate("dob");
                        gender = resultSet.getString("gender");
                        createdOn = resultSet.getTimestamp("created_on");
                        status = new Status(resultSet.getInt("status_id"));
                        country = new Country(resultSet.getInt("country_id"));
                        userType = new UserType(resultSet.getInt("user_type_id"));
                    } else {
                        System.out.println("user showed signuped but not found in db");
                    }
                    return true;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAboutMe() {
        return aboutMe;
    }

    public void setAboutMe(String aboutMe) {
        this.aboutMe = aboutMe;
    }

    public String getProfilePic() {
        return profilePic;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Timestamp getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Timestamp createdOn) {
        this.createdOn = createdOn;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }
}
