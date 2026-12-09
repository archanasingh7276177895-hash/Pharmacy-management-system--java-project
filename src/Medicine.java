public class Medicine {

	private int medicineId;
	private String name;
	private String brand;
	private double price;
	private int quantity;
	private String expiryDate;

	public Medicine(int medicineId, String name, String brand, double price, int quantity, String expiryDate) {
		this.medicineId = medicineId;
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.quantity = quantity;
		this.expiryDate = expiryDate;
	}

	public int getMedicineId() {
		return medicineId;
	}

	public void setMedicineId(int medicineId) {
		this.medicineId = medicineId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	@Override
	public String toString() {
		return "Med ID: " + medicineId + ",  Name: " + name + " (" + brand + "),  Price: Rs." 
				+ price + ",  Qty: " + quantity + ",  Exp: " + expiryDate;
	}
}