package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DiscountUpdater {
	public void updateDiscount(int typeId, int discount) throws SQLException {
		Connection con = DBConn.getConnection(); // Replace with your actual DB connection method

		String sql = "UPDATE discount SET discount=? WHERE Type_id=?";

		PreparedStatement pre_stm = con.prepareStatement(sql);

		pre_stm.setInt(1, discount);
		pre_stm.setInt(2, typeId);
		int rowsAffected = pre_stm.executeUpdate();

		if (rowsAffected > 0) {
			System.out.println("Discount updated successfully for type_id: " + typeId);
		} else {
			System.out.println("No record found with type_id: " + typeId);
		}

		// Close the statement and connection
		pre_stm.close();
		con.close();

	}
}
