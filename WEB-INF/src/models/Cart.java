package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import utils.DatabaseConnection;

public class Cart {
    private Integer cartId;
    private Timestamp cartDate;
    private Integer cartTotal;
    private Integer coursesAdded;
    private String transactionPic;
    private User user;
    private Status status;
    
    public Integer getCartId() {
        return cartId;
    }
    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }
    public Timestamp getCartDate() {
        return cartDate;
    }
    public void setCartDate(Timestamp cartDate) {
        this.cartDate = cartDate;
    }
    public Integer getCartTotal() {
        return cartTotal;
    }
    public void setCartTotal(Integer cartTotal) {
        this.cartTotal = cartTotal;
    }
    public Integer getCoursesAdded() {
        return coursesAdded;
    }
    public void setCoursesAdded(Integer coursesAdded) {
        this.coursesAdded = coursesAdded;
    }
    public String getTransactionPic() {
        return transactionPic;
    }
    public void setTransactionPic(String transactionPic) {
        this.transactionPic = transactionPic;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }

    // Check if a cart exists for the user
    public boolean cartExists() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String query = "SELECT * FROM carts WHERE user_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, user.getUserId());
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                this.cartId = resultSet.getInt("cart_id");
                this.cartDate = resultSet.getTimestamp("cart_date");
                this.cartTotal = resultSet.getInt("cart_total");
                this.coursesAdded = resultSet.getInt("courses_added");
                this.transactionPic = resultSet.getString("transaction_pic");

                return true;
            }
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

    // Create a new cart for the user
    public void createCart(Course course) {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String query = "INSERT INTO carts (cart_total, courses_added, user_id, status_id) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            statement.setInt(1, course.getPrice());
            statement.setInt(2, 1);
            statement.setInt(3, user.getUserId());
            statement.setInt(4, status.getStatusId());
            statement.executeUpdate();

            ResultSet generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                this.cartId = generatedKeys.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean addToCart(Course course) {
        Connection connection = DatabaseConnection.getConnection();
        try {
            if (cartExists()) {
                // Cart exists, update the existing record
                String updateQuery = "UPDATE carts SET cart_total = ?, courses_added = ? WHERE cart_id = ?";
                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
                updateStatement.setInt(1, cartTotal + course.getPrice()); // Assuming `getPrice()` returns the course price
                updateStatement.setInt(2, coursesAdded + 1);
                updateStatement.setInt(3, cartId);
                updateStatement.executeUpdate();

                return true;
            } else {
                // Cart does not exist, create a new cart
                createCart(course);
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public Cart getCart() {
        Connection connection = DatabaseConnection.getConnection();
        try {
            String query = "SELECT * from carts WHERE user_id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, user.getUserId());
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Cart cart = new Cart();
                cart.setCartId(resultSet.getInt("cart_id"));
                cart.setCartDate(resultSet.getTimestamp("cart_date"));
                cart.setCartTotal(resultSet.getInt("cart_total"));
                cart.setCoursesAdded(resultSet.getInt("courses_added"));
                cart.setTransactionPic(resultSet.getString("transaction_pic"));
                cart.setUser(user);
                cart.setStatus(status);

                return cart;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
