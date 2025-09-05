package domain;

public class Bookings {

	private int bookingid;
	private int vehicleid;
	private int userid;
	private String bookingdate;
	private String is_sold;
	private String solddate;
	Users user;
	Vehicle vehicle;

	public Bookings() {
	}

	public Bookings(int vehicleId, int userId, String bookingDate) {
		this.vehicleid = vehicleId;
		this.userid = userId;
		this.bookingdate = bookingDate;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public int getBookingid() {
		return bookingid;
	}

	public void setBookingid(int bookingid) {
		this.bookingid = bookingid;
	}

	public int getVehicleid() {
		return vehicleid;
	}

	public void setVehicleid(int vehicleid) {
		this.vehicleid = vehicleid;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getBookingdate() {
		return bookingdate;
	}

	public void setBookingdate(String bookingdate) {
		this.bookingdate = bookingdate;
	}

	public String getIs_sold() {
		return is_sold;
	}

	public void setIs_sold(String is_sold) {
		this.is_sold = is_sold;
	}

	public String getSolddate() {
		return solddate;
	}

	public void setSolddate(String solddate) {
		this.solddate = solddate;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Users getUser() {
		return this.user;
	}

}
