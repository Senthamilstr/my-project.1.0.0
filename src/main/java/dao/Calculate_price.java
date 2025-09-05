package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Calculate_price {
	public void final_price() throws SQLException {
		Connection con = DBConn.getConnection();

		String sql = "SELECT vehicle.vehicle_id, vehicle.type_id, vehicle.price, vehicle.vehicle_number, vehicle.name, discount.discount "
				+ "FROM vehicle " + "INNER JOIN discount ON discount.type_id = vehicle.type_id";

		PreparedStatement pre_stm = con.prepareStatement(sql);

		ResultSet result = pre_stm.executeQuery();

		while (result.next()) {
			int vehicleId = result.getInt("vehicle_id");
			int typeId = result.getInt("type_id");
			double price = result.getDouble("price");
			String vehicleNumber = result.getString("vehicle_number");
			String vehicleName = result.getString("name");
			double discountPercentage = result.getDouble("discount");

			double discountAmount = (price * discountPercentage) / 100;

			double finalPrice = price - discountAmount;

			System.out.println(
					"Vehicle ID: " + vehicleId + ", Type ID: " + typeId + ", Price: " + price + ", Vehicle Number: "
							+ vehicleNumber + ", Name: " + vehicleName + ", Discount Percentage: " + discountPercentage
							+ "%, Discount Amount: " + discountAmount + ", Final Price after Discount: " + finalPrice);
		}

		result.close();
		pre_stm.close();
		con.close();
	}

}
