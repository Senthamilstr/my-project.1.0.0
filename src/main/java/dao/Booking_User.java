package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import domain.Bookings;
import domain.Users;
import domain.Vehicle;

public class Booking_User {

	public void booking() throws SQLException {
		Connection con = DBConn.getConnection();
		Bookings book = new Bookings();
		Users user = new Users();

		int registered = 0;

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Vehicle ID :");
		book.setVehicleid(sc.nextInt());
		System.out.print("Enter Account Number :");
		book.setUserid(sc.nextInt());
		System.out.print("Enter Booking Date :");
		book.setBookingdate(sc.next());
		String e = "insert into booking(vehicle_id,userid,booking_date) values(?,?,?)";
		PreparedStatement pre_stm = con.prepareStatement(e);
		pre_stm.setInt(1, book.getVehicleid());
		pre_stm.setInt(2, book.getUserid());
		pre_stm.setString(3, book.getBookingdate());

		registered = pre_stm.executeUpdate();

		if (registered == 1) {
			System.out.println("Booking completed successfully!!!");
		} else {
			System.out.println("Error occured while booking ");
		}

	}

	public void view_booked_vehicles(int userid) throws SQLException {
		Users users = new Users();
		Connection con = DBConn.getConnection(); // Replace with your actual DB connection method

		String sql = "SELECT * FROM booking " + "INNER JOIN vehicle ON vehicle.vehicle_id = booking.vehicle_id "
				+ "WHERE booking.userid = ?";

		PreparedStatement pre_stm = con.prepareStatement(sql);

		pre_stm.setInt(1, userid);
		ResultSet result = pre_stm.executeQuery();

		List<Vehicle> booked_vehicles = new ArrayList<>();

		while (result.next()) {
			Vehicle vehicle = new Vehicle();
			vehicle.setVehicleid(result.getInt("vehicle_id"));
			vehicle.setTypeid(result.getInt("type_id"));
			vehicle.setName(result.getString("name"));
			vehicle.setPrice(result.getString("price"));
			vehicle.setVehiclenum(result.getString("vehicle_number"));

			booked_vehicles.add(vehicle);
		}

		for (Vehicle vehicle : booked_vehicles) {
			System.out.print("Vehicle ID: " + vehicle.getVehicleid());
			System.out.print("\tType ID: " + vehicle.getTypeid());
			System.out.print("\tName: " + vehicle.getName());
			System.out.print("\tPrice: " + vehicle.getPrice());
			System.out.println("\tVehicle Number: " + vehicle.getVehiclenum());
		}

		result.close();
		pre_stm.close();
		con.close();

	}

}
