package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookingDetails_admin {
	public void getBookingDetails() {
		Connection con = DBConn.getConnection(); // Replace with your actual DB connection method

		try {
			// Define the SQL query to retrieve booking details
			String sql = "SELECT booking.booking_id, booking.userid, booking.vehicle_id, booking.booking_date, "
					+ "users.username, vehicle.vehicle_number, vehicle.name, vehicle.price, vehicle.type_id "
					+ "FROM booking " + "INNER JOIN vehicle ON booking.vehicle_id = vehicle.vehicle_id "
					+ "INNER JOIN users ON booking.userid = users.userid";

			// Prepare the statement with the SQL query
			PreparedStatement pre_stm = con.prepareStatement(sql);

			// Execute the query
			ResultSet result = pre_stm.executeQuery();

			// Process the results
			while (result.next()) {
				int bookingId = result.getInt("booking_id");
				int userId = result.getInt("userid");
				int vehicleId = result.getInt("vehicle_id");
				String bookingDate = result.getString("booking_date"); // Assuming booking_date is of type DATE
				String username = result.getString("username");
				String vehicleNumber = result.getString("vehicle_number");
				String vehicleName = result.getString("name");
				double vehiclePrice = result.getDouble("price");
				int vehicleTypeId = result.getInt("type_id");

				// Display the retrieved booking details
				System.out.println("Booking ID: " + bookingId);
				System.out.println("User ID: " + userId);
				System.out.println("Vehicle ID: " + vehicleId);
				System.out.println("Booking Date: " + bookingDate);
				System.out.println("Username: " + username);
				System.out.println("Vehicle Number: " + vehicleNumber);
				System.out.println("Vehicle Name: " + vehicleName);
				System.out.println("Vehicle Price: " + vehiclePrice);
				System.out.println("Vehicle Type ID: " + vehicleTypeId);
				System.out.println("---------------------------------------");
			}

			// Close resources
			result.close();
			pre_stm.close();
			con.close();

		} catch (SQLException e) {
			// Handle SQL exceptions
			System.out.println("Error executing the query: " + e.getMessage());
			e.printStackTrace();
		}
	}
}