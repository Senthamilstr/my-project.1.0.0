package com.agira.my_project;

import java.sql.SQLException;
import java.util.Scanner;

import dao.BookingDetails_admin;
import dao.Booking_User;
import dao.Calculate_price;
import dao.DiscountUpdater;
import dao.Feedback;
import dao.FeedbackDetails;
import dao.Insert_vechicle;
import dao.Login;
import dao.Register;
import dao.View_discount;
import dao.View_vehicle;
import dao.view_vehicle_admin;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) throws SQLException {
		App obj = new App();
//		DBConn a = new DBConn();
//		a.getConnection();
//	}     ------------user-------------user-----------user
		Register a = new Register();
//		a.registerUser();
		Login b = new Login();
		// b.login();
		View_vehicle c = new View_vehicle();
//		c.view_vehicle_byuser();
		Booking_User d = new Booking_User();
//		d.booking();
		Booking_User e = new Booking_User();
//	e.view_booked_vehicles(2);
		View_discount f = new View_discount();
//		f.viewDiscountDetails();
		Calculate_price g = new Calculate_price();
//		g.final_price();
		Feedback h = new Feedback();
//		h.insertFeedback(null, 0, 0);
//		-----------------admin-----------------
		Insert_vechicle v = new Insert_vechicle();
//		a.insertVehicle();
		view_vehicle_admin o = new view_vehicle_admin();
//		b.getAvailableVehicles(true);
		// ---------------update discount -------------
		DiscountUpdater k = new DiscountUpdater();
//		Scanner sc = new Scanner(System.in);
//
//		System.out.print("Enter type_id: ");
//		int typeId = sc.nextInt();
//
//		System.out.print("Enter new discount (e.g., 0.20 for 20%): ");
//		int discount = sc.nextInt();
//
//		c.updateDiscount(typeId, discount);
//
//		sc.close();
		// ---------------//------------------------------
		BookingDetails_admin l = new BookingDetails_admin();
//		d.getBookingDetails();
		FeedbackDetails m = new FeedbackDetails();
		// m.getFeedbackDetails();
		// int j = 10;
		// for (int i = 0; i <= j; i++) {
		Scanner sc = new Scanner(System.in);
		// Prompt user for input
		System.out.println("WELCOME TO VEHICLE RENT APPLICATION");
		System.out.println("Enter 1 - Register");
		System.out.println("Enter 2 - login");

		int choice = sc.nextInt(); // Read user input

		// Call the appropriate method based on the input
		switch (choice) {
		case 1:
			a.registerUser();
			break;
		case 2:
			b.login();
			// Users users = new Users();
			// boolean is_admin = users.isAdmin();
			// users.setIsAdmin(is_admin);
////				if ((is_admin != false)) {
////					System.out.println("Hi admin");
////				}
			break;
		}

//		int z = 1;
//		for (int i = 0; i <= z; i++) {
//			switch (choice) {
//			case 3:
//				c.view_vehicle_byuser();
//				break;
//			case 4:
//				f.viewDiscountDetails();
//				break;
//			case 5:
//				g.final_price();
//				break;
//			case 6:
//				d.booking();
//				break;
//
//			case 7:
//				Scanner s = new Scanner(System.in);
//				System.out.println("Enter Account number ");
//				Users user1 = new Users();
//				user1.setUserid(sc.nextInt());
//				e.view_booked_vehicles(user1.getUserid());
//				break;
//
//			case 8:
//				h.insertFeedback(null, choice, choice);
//				break;
//			case 9:
//				App ap = new App();
//				ap.exit();
//				// default:
//				// System.out.println("Invalid input! Please enter valid");
//				break;
//			}
//		}

	}

	public void exit() {

		System.out.println("Thank You for visiting");
		System.exit(0);

	}

}