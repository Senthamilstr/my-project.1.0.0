package domain;

public class Discount {
	private int typeid;
	private String typeName;
	private int discount;

	public Discount(int typeid, String typeName, int discount) {
		this.typeid = typeid;
		this.typeName = typeName;
		this.discount = discount;
	}

	public Discount() {
		// TODO Auto-generated constructor stub
	}

	public int getTypeid() {
		return typeid;
	}

	public void setTypeid(int typeid) {
		this.typeid = typeid;
	}

	public int getDiscount() {
		return discount;
	}

	public void setDiscount(int discount) {
		this.discount = discount;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
}
