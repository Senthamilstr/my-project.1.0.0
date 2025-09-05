package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class View_discount {
	public void viewDiscountDetails() throws SQLException {
		Connection con = DBConn.getConnection(); // Replace with your actual DB connection method

		String sql = "SELECT vehicle_type.type_id, vehicle_type.type_name, discount.discount " + "FROM discount "
				+ "JOIN vehicle_type ON vehicle_type.type_id = discount.type_id";

		PreparedStatement pre_stm = con.prepareStatement(sql);

		ResultSet result = pre_stm.executeQuery();

		while (result.next()) {
			int typeId = result.getInt("type_id");
			String typeName = result.getString("type_name");
			double discountValue = result.getDouble("discount");

			System.out.println("Type ID: " + typeId + ", Type Name: " + typeName + ", Discount: " + discountValue);
		}

		result.close();
		pre_stm.close();
		con.close();

	}
}