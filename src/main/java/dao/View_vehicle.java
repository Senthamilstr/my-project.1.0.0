package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import domain.Vehicle;

public class View_vehicle {
	public void view_vehicle_byuser() throws SQLException {
		Connection con_obj = DBConn.getConnection();
		List<Vehicle> avail_vehicles = new ArrayList<Vehicle>();
		String c = "select * from vehicle where is_available=true";
		PreparedStatement pre_stm = con_obj.prepareStatement(c);
		ResultSet result = pre_stm.executeQuery();

		while (result.next() == true) {
			int vehicle_id = result.getInt("vehicle_id");
			int type_id = result.getInt("type_id");
			String name = result.getString("name");
			String price = result.getString("price");
			String vehicle_number = result.getString("vehicle_number");

			avail_vehicles.add(new Vehicle(vehicle_id, type_id, name, price, vehicle_number));
		}

		Iterator<Vehicle> itr = avail_vehicles.iterator();

		while (itr.hasNext()) {
			Vehicle vehicle = (Vehicle) itr.next();
			System.out.println("Vehicle ID : " + vehicle.getVehicleid());
			System.out.println("Type ID : " + vehicle.getTypeid());
			System.out.println("Name : " + vehicle.getName());
			System.out.println("Price : " + vehicle.getPrice());
			System.out.println("Vehicle number : " + vehicle.getVehiclenum());

			System.out.println("------------------------------------------------------------");
		}

	}

}
