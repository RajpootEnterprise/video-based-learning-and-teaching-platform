package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import utils.DatabaseConnection;

public class CartItem {
    private Integer cartItemsId;
    private Integer price;
    private Integer discount;
    private Cart cart;
    private Course course;

    // Getters and Setters
    public Integer getCartItemsId() {
        return cartItemsId;
    }
    public void setCartItemsId(Integer cartItemsId) {
        this.cartItemsId = cartItemsId;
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
    public Cart getCart() {
        return cart;
    }
    public void setCart(Cart cart) {
        this.cart = cart;
    }
    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }

    // Add a course to the cart_items table
    public boolean addToCartItems() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String query = "INSERT INTO cart_items (cart_id, course_id, price, discount) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, cart.getCartId());
            statement.setInt(2, course.getCourseId());
            statement.setInt(3, course.getPrice());
            statement.setInt(4, course.getDiscount());
            statement.executeUpdate();

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return false;
    }

    public boolean exists() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String query = "SELECT * FROM cart_items WHERE cart_id = ? AND course_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, cart.getCartId());
            statement.setInt(2, course.getCourseId());
            return statement.executeQuery().next();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
