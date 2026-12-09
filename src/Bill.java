public class Bill {

	private int billId;
	private int customerId;
	private String customerName;
	private int medicineId;
	private String medicineName;
	private double unitPrice;
	private int quantityPurchased;
	private double totalAmount;

	public Bill(int billId, int customerId, String customerName, int medicineId,
			String medicineName, double unitPrice, int quantityPurchased) {
		this.billId = billId;
		this.customerId = customerId;
		this.customerName = customerName;
		this.medicineId = medicineId;
		this.medicineName = medicineName;
		this.unitPrice = unitPrice;
		this.quantityPurchased = quantityPurchased;
		this.totalAmount = unitPrice * quantityPurchased;
	}

	public int getBillId() {
		return billId;
	}

	public void setBillId(int billId) {
		this.billId = billId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getMedicineId() {
		return medicineId;
	}

	public void setMedicineId(int medicineId) {
		this.medicineId = medicineId;
	}

	public String getMedicineName() {
		return medicineName;
	}

	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
		this.totalAmount = this.unitPrice * this.quantityPurchased;
	}

	public int getQuantityPurchased() {
		return quantityPurchased;
	}

	public void setQuantityPurchased(int quantityPurchased) {
		this.quantityPurchased = quantityPurchased;
		this.totalAmount = this.unitPrice * this.quantityPurchased;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	@Override
	public String toString() {
		return "Bill ID: " + billId + " ,  Customer: " + customerName + " (ID: " + customerId + ")"
				+ " ,  Medicine: " + medicineName + "  ,  Qty: " + quantityPurchased
				+ " , Unit Price: Rs." + unitPrice + " , Total: Rs." + totalAmount;
	}
}
