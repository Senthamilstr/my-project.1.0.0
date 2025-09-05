package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Feedback {

	public void insertFeedback(String feedbackDetails, int userId, int bookingId) throws SQLException {
		Connection con = DBConn.getConnection();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Feedback Details: ");
		String feedbackDetails1 = sc.nextLine();

		System.out.print("Enter User ID: ");
		int userIdd = sc.nextInt();

		System.out.print("Enter Booking ID: ");
		int bookingIdd = sc.nextInt();
		String sql = "INSERT INTO feedback(feedback_details, userid, booking_id) VALUES (?, ?, ?)";

		PreparedStatement pre_stm = con.prepareStatement(sql);

		pre_stm.setString(1, feedbackDetails1);
		pre_stm.setInt(2, userIdd);
		pre_stm.setInt(3, bookingIdd);

		int rowsAffected = pre_stm.executeUpdate();
		if (rowsAffected > 0) {
			System.out.println("Feedback inserted successfully.");
		} else {
			System.out.println("Failed to insert feedback.");
		}

		pre_stm.close();
		con.close();
	}

//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		try {
//			// Get user input for feedback details, userid, and booking_id
//			System.out.print("Enter Feedback Details: ");
//			String feedbackDetails = sc.nextLine();
//
//			System.out.print("Enter User ID: ");
//			int userId = sc.nextInt();
//
//			System.out.print("Enter Booking ID: ");
//			int bookingId = sc.nextInt();
//
//			// Create an instance of FeedbackInsertion and call the insertFeedback method
//			FeedbackInsertion feedbackInsertion = new FeedbackInsertion();
//			feedbackInsertion.insertFeedback(feedbackDetails, userId, bookingId);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		} finally {
//			sc.close();
//		}
//	}
}
