package com.example.bookingservice.repository;

import com.example.bookingservice.entity.Booking;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class BookingRepository {

    private static final String URL =
            "jdbc:mysql://localhost:3308/booking_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    @PostConstruct
    public void init() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            createBookingsTableIfNotExists();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("MySQL JDBC Driver not found", e);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    private void createBookingsTableIfNotExists() {
        String sql = """
                CREATE TABLE IF NOT EXISTS bookings (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    customer_id BIGINT,
                    customer_name VARCHAR(255),
                    provider_id BIGINT,
                    provider_name VARCHAR(255),
                    offer_id BIGINT,
                    category_name VARCHAR(255),
                    price DECIMAL(38,2),
                    status VARCHAR(255),
                    booking_date DATETIME
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);
            System.out.println("Bookings table checked/created successfully in MySQL");

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to create bookings table", e);
        }
    }

    public Booking save(Booking booking) {
        String sql = """
                INSERT INTO bookings
                (customer_id, customer_name, provider_id, provider_name, offer_id, category_name, price, status, booking_date)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setLong(1, booking.getCustomerId());
            statement.setString(2, booking.getCustomerName());
            statement.setLong(3, booking.getProviderId());
            statement.setString(4, booking.getProviderName());
            statement.setLong(5, booking.getOfferId());
            statement.setString(6, booking.getCategoryName());
            statement.setBigDecimal(7, booking.getPrice());
            statement.setString(8, booking.getStatus());

            if (booking.getBookingDate() != null) {
                statement.setTimestamp(9, Timestamp.valueOf(booking.getBookingDate()));
            } else {
                statement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
            }

            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    booking.setId(generatedKeys.getLong(1));
                }
            }

            return booking;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save booking", e);
        }
    }

    public Booking findById(Long id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToBooking(resultSet);
                }
            }

            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to find booking by id", e);
        }
    }

    public List<Booking> findAll() {
        String sql = "SELECT * FROM bookings";
        List<Booking> bookings = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                bookings.add(mapResultSetToBooking(resultSet));
            }

            return bookings;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to get all bookings", e);
        }
    }

    public List<Booking> findByCustomerId(Long customerId) {
        String sql = "SELECT * FROM bookings WHERE customer_id = ?";
        List<Booking> bookings = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, customerId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    bookings.add(mapResultSetToBooking(resultSet));
                }
            }

            return bookings;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to get bookings by customer id", e);
        }
    }

    public List<Booking> findByProviderId(Long providerId) {
        String sql = "SELECT * FROM bookings WHERE provider_id = ?";
        List<Booking> bookings = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, providerId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    bookings.add(mapResultSetToBooking(resultSet));
                }
            }

            return bookings;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to get bookings by provider id", e);
        }
    }

    private Booking mapResultSetToBooking(ResultSet resultSet) throws SQLException {
        Booking booking = new Booking();

        booking.setId(resultSet.getLong("id"));
        booking.setCustomerId(resultSet.getLong("customer_id"));
        booking.setCustomerName(resultSet.getString("customer_name"));
        booking.setProviderId(resultSet.getLong("provider_id"));
        booking.setProviderName(resultSet.getString("provider_name"));
        booking.setOfferId(resultSet.getLong("offer_id"));
        booking.setCategoryName(resultSet.getString("category_name"));

        BigDecimal price = resultSet.getBigDecimal("price");
        booking.setPrice(price);

        booking.setStatus(resultSet.getString("status"));

        Timestamp bookingDate = resultSet.getTimestamp("booking_date");
        if (bookingDate != null) {
            booking.setBookingDate(bookingDate.toLocalDateTime());
        }

        return booking;
    }
}