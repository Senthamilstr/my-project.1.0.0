package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class view_vehicle_admin {
	public void getAvailableVehicles(boolean isAvailable) {
		Connection con = DBConn.getConnection();
		String sql = "SELECT * FROM vehicle WHERE is_available=?";

		try {

			PreparedStatement pre_stm = con.prepareStatement(sql);

			pre_stm.setBoolean(1, isAvailable);
			ResultSet result = pre_stm.executeQuery();

			while (result.next()) {
				int vehicleId = result.getInt("vehicle_id");
				int typeId = result.getInt("type_id");
				String name = result.getString("name");
				String price = result.getString("price");
				String vehicleNumber = result.getString("vehicle_number");
				boolean isVehicleAvailable = result.getBoolean("is_available");

				System.out.println("Vehicle ID: " + vehicleId);
				System.out.println("Type ID: " + typeId);
				System.out.println("Name: " + name);
				System.out.println("Price: " + price);
				System.out.println("Vehicle Number: " + vehicleNumber);
				System.out.println("Is Available: " + isVehicleAvailable);
				System.out.println("----------");
			}

			result.close();
			pre_stm.close();
			con.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
