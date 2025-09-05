package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import com.agira.my_project.*;
import domain.Users;

public class Login {

	public final void login() throws SQLException {
		Connection con = DBConn.getConnection();
		Users users = new Users();

		List userDetail = null;
		Scanner sc = new Scanner(System.in);
		System.out.print("Username :");
		users.setUsername(sc.next());
		System.out.print("Password :");
		users.setPassword(sc.next());
		String s = "select  username,passcode,userid, is_admin from users where username=? and passcode=?";
		PreparedStatement pre_stm = con.prepareStatement(s);
		pre_stm.setString(1, users.getUsername());
		pre_stm.setString(2, users.getPassword());

		ResultSet result = pre_stm.executeQuery();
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

		if (result.next() == true) {

			boolean is_admin = result.getBoolean("is_admin");
			String username = result.getString("username");
			int userid = result.getInt("userid");
			users.setIsAdmin(is_admin);
			users.setUsername(username);
			users.setUserId(userid);
			// boolean i = users.isAdmin();
			if (is_admin == false) {
				System.out.println("logedin successfully");
				System.out.println("your Account Number is " + userid);
				int j = 10;
				for (int i = 0; i <= j; i++) {
					System.out.println("Enter 3 -view vehicle for booking");
					System.out.println("Enter 4 -view discount");
					System.out.println("Enter 5 -price of vehicle after discount ");
					System.out.println("Enter 6 -book vehicle");
					System.out.println("Enter 7 -view booked vehicle");
					System.out.println("Enter 8 -give feedback");
					System.out.println("Enter 9 -LOG OUT ");
					int choice = sc.nextInt();
					switch (choice) {
					case 3:
						c.view_vehicle_byuser();
						break;
					case 4:
						f.viewDiscountDetails();
						break;
					case 5:
						g.final_price();
						break;
					case 6:
						d.booking();
						break;

					case 7:
						Scanner sc1 = new Scanner(System.in);
						System.out.println("Enter Account number ");
						Users user1 = new Users();
						user1.setUserid(sc1.nextInt());
						e.view_booked_vehicles(user1.getUserid());
						break;

					case 8:
						h.insertFeedback(null, choice, choice);
						break;
					case 9:
						App ap = new App();
						ap.exit();
						// default:
						// System.out.println("Invalid input! Please enter valid");
						break;
					}
				}
			} else {

				System.out.println("Admin logged in successfully.");
				while (true) {
					System.out.println("Enter 1 - Register vehicle");
					System.out.println("Enter 2 - view available vehicle");
					System.out.println("Enter 3 - Update Discount");
					System.out.println("Enter 4 - view booking details");
					System.out.println("Enter 5 - view feedback ");
					Scanner sc1 = new Scanner(System.in);
					int choice = sc1.nextInt();
					switch (choice) {
					case 1:
						Insert_vechicle l = new Insert_vechicle();
						l.insertVehicle();
						break;
					case 2:
						// view_vehicle_admin c11 = new view_vehicle_admin();
						o.getAvailableVehicles(true);
						break;
					case 3:
						DiscountUpdater k1 = new DiscountUpdater();
						Scanner sc11 = new Scanner(System.in);

						System.out.print("Enter type_id: ");
						int typeId = sc11.nextInt();

						System.out.print("Enter new discount (e.g., 0.20 for 20%): ");
						int discount = sc11.nextInt();

						k1.updateDiscount(typeId, discount);

						break;
					case 4:
						BookingDetails_admin z = new BookingDetails_admin();
						z.getBookingDetails();
					case 5:
						FeedbackDetails m = new FeedbackDetails();
						m.getFeedbackDetails();
						break;
					default:
						System.out.println("Invalid input! Please enter valid");
						break;
					}

				}
			}
		} else {

			System.out.println("login failed please check the username and password");
		}

	}
}
