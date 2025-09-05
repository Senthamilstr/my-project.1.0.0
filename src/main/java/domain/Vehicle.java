package domain;

public class Vehicle {

	private int vehicleid;
	private int typeid;
	private String name;
	private String price;
	private String vehiclenum;
	private boolean isavailable;

	public Vehicle(int typeid, String name, String price, String vehiclenum, boolean isavailable) {
		this.typeid = typeid;
		this.name = name;
		this.price = price;
		this.vehiclenum = vehiclenum;
		this.isavailable = isavailable;
	}

	public Vehicle(int vehicleid, int typeid, String name, String price, String vehiclenum) {
		this.vehicleid = vehicleid;
		this.typeid = typeid;
		this.name = name;
		this.price = price;
		this.vehiclenum = vehiclenum;

	}

	public Vehicle(int vehicleid, int typeid, String name, String price, String vehiclenum, boolean isavailable) {
		this.vehicleid = vehicleid;
		this.typeid = typeid;
		this.name = name;
		this.price = price;
		this.vehiclenum = vehiclenum;
		this.isavailable = isavailable;
	}

	public Vehicle() {
		// TODO Auto-generated constructor stub
	}

	public int getVehicleid() {
		return vehicleid;
	}

	public void setVehicleid(int vehicleid) {
		this.vehicleid = vehicleid;
	}

	public int getTypeid() {
		return typeid;
	}

	public void setTypeid(int typeid) {
		this.typeid = typeid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getVehiclenum() {
		return vehiclenum;
	}

	public void setVehiclenum(String vehiclenum) {
		this.vehiclenum = vehiclenum;
	}

	public boolean getisIsavailable() {
		return isavailable;
	}

	public void setIsavailable(boolean isavailable) {
		this.isavailable = isavailable;
	}

}
