package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Insert_vechicle {
	public void insertVehicle() throws SQLException {

		try {
			Connection con = DBConn.getConnection(); // Replace with your actual DB connection method

			Scanner sc = new Scanner(System.in);

			System.out.print("Enter type_id: ");
			int typeId = sc.nextInt();

			System.out.print("Enter vehicle name: ");
			String name = sc.next();

			System.out.print("Enter price: ");
			String price = sc.next();

			System.out.print("Enter vehicle number: ");
			String vehicleNumber = sc.next();

			System.out.print("Is the vehicle available (true/false): ");
			boolean isAvailable = sc.nextBoolean();

			String query = "INSERT INTO vehicle (type_id, name, price, vehicle_number, is_available) VALUES (?, ?, ?, ?, ?)";

			PreparedStatement pre_stm = con.prepareStatement(query);

			pre_stm.setInt(1, typeId);
			pre_stm.setString(2, name);
			pre_stm.setString(3, price);
			pre_stm.setString(4, vehicleNumber);
			pre_stm.setBoolean(5, isAvailable);

			int rowsAffected = pre_stm.executeUpdate();

			if (rowsAffected > 0) {
				System.out.println("Vehicle inserted successfully!");
			} else {
				System.out.println("Failed to insert vehicle.");
			}

			pre_stm.close();
			con.close();
		} catch (InputMismatchException e) {

		}
	}
}