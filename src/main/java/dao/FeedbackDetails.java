package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FeedbackDetails {
	public void getFeedbackDetails() {
		Connection con = DBConn.getConnection(); // Replace with your actual DB connection method

		try {
			String sql = "SELECT * FROM feedback";

			PreparedStatement pre_stm = con.prepareStatement(sql);

			ResultSet result = pre_stm.executeQuery();

			while (result.next()) {
				int feedbackId = result.getInt("feedback_id");
				String feedbackDetails = result.getString("feedback_details");
				int userId = result.getInt("userid");
				int bookingId = result.getInt("booking_id");

				System.out.println("Feedback ID: " + feedbackId);
				System.out.println("Feedback Details: " + feedbackDetails);
				System.out.println("User ID: " + userId);
				System.out.println("Booking ID: " + bookingId);
				System.out.println("---------------------------------------");
			}

			// Close resources
			result.close();
			pre_stm.close();
			con.close();

		} catch (SQLException e) {

			System.out.println("Error executing the query: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
