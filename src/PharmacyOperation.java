import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PharmacyOperation {

	private ArrayList<Medicine> stockList = new ArrayList<>();
	private ArrayList<Customer> customerList = new ArrayList<>();
	private ArrayList<Bill> billList = new ArrayList<>();

	// 1. Add new stock
	public void addStock(Scanner sc) {
		System.out.print("Enter Medicine ID: ");
		int medId = sc.nextInt();
		sc.nextLine(); 

		System.out.print("Enter Medicine Name: ");
		String medName = sc.nextLine();

		System.out.print("Enter Brand/Manufacturer: ");
		String brand = sc.nextLine();

		System.out.print("Enter Unit Price: ");
		double price = sc.nextDouble();

		System.out.print("Enter Stock Quantity: ");
		int qty = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Expiry Date (MM/YYYY): ");
		String expiry = sc.nextLine();

		Medicine med = new Medicine(medId, medName, brand, price, qty, expiry);
		stockList.add(med);
		System.out.println("Stock added successfully!");
	}

	// 2. Add customer details
	public void addCustomer(Scanner sc) {
		System.out.print("Enter Customer ID: ");
		int custId = sc.nextInt();
		sc.nextLine(); // consume leftover newline

		System.out.print("Enter Customer Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Age: ");
		int age = sc.nextInt();

		System.out.print("Enter Contact Number: ");
		String contact = sc.next();

		System.out.print("Enter Gender (M/F/O): ");
		char gender = sc.next().toUpperCase().charAt(0);

		Customer customer = new Customer(custId, name, age, contact, gender);
		customerList.add(customer);
		System.out.println("Customer added successfully!");
	}

	// 3. Edit customer details
	public void editCustomer(Scanner sc) {
		if (customerList.isEmpty()) {
			System.out.println("No customers found to edit.");
			return;
		}

		System.out.print("Enter Customer ID to edit: ");
		int editId = sc.nextInt();
		sc.nextLine();

		//for - each loop
		for (Customer c : customerList) {
			if (c.getCustomerId() == editId) {
				System.out.print("Enter New Name (current: " + c.getName() + "): ");
				c.setName(sc.nextLine());

				System.out.print("Enter New Age (current: " + c.getAge() + "): ");
				c.setAge(sc.nextInt());

				System.out.print("Enter New Contact (current: " + c.getContact() + "): ");
				c.setContact(sc.next());

				System.out.print("Enter New Gender (current: " + c.getGender() + "): ");
				c.setGender(sc.next().toUpperCase().charAt(0));

				System.out.println("Customer details updated successfully!");
				return;
			}
		}
		System.out.println("Customer with ID " + editId + " not found.");
	}

	// 4. Remove customer details
	
		public void removeCustomer(Scanner sc) {
			if (customerList.isEmpty()) {
				System.out.println("No customers found to remove.");
				return;
			}

			System.out.print("Enter Customer ID to remove: ");
			int removeId = sc.nextInt();

			Iterator<Customer> itr = customerList.iterator();
			while (itr.hasNext()) {
				Customer c = itr.next();
				if (c.getCustomerId() == removeId) {
					itr.remove();
					System.out.println("Customer with ID " + removeId + " removed successfully!");
					return;
				}
			}

			System.out.println("Customer with ID " + removeId + " not found.");
		}
	// 5. Generate Bill
	public void generateBill(Scanner sc) {
		System.out.print("Enter Bill ID: ");
		int billId = sc.nextInt();

		System.out.print("Enter Customer ID: ");
		int cId = sc.nextInt();
		Customer selectedCustomer = findCustomerById(cId);
		if (selectedCustomer == null) {
			System.out.println("Customer not found. Please register customer first.");
			return;
		}

		System.out.print("Enter Medicine ID: ");
		int mId = sc.nextInt();
		Medicine selectedMedicine = findMedicineById(mId);
		if (selectedMedicine == null) {
			System.out.println("Medicine not found in stock.");
			return;
		}

		System.out.print("Enter Quantity to Buy (Available: " + selectedMedicine.getQuantity() + "): ");
		int buyQty = sc.nextInt();
		if (buyQty <= 0 || buyQty > selectedMedicine.getQuantity()) {
			System.out.println("Insufficient or invalid stock quantity.");
			return;
		}

		// Deduct sold quantity from stock
		selectedMedicine.setQuantity(selectedMedicine.getQuantity() - buyQty);

		// Create and store Bill POJO
		Bill bill = new Bill(
				billId,
				selectedCustomer.getCustomerId(),
				selectedCustomer.getName(),
				selectedMedicine.getMedicineId(),
				selectedMedicine.getName(),
				selectedMedicine.getPrice(),
				buyQty
		);
		billList.add(bill);

		System.out.println("\n--- Receipt Generated ---");
		System.out.println(bill);
	}

	// 6. View all records
	public void viewAllRecords() {
		System.out.println("\n--- Available Medicine Stock ---");
		if (stockList.isEmpty()) {
			System.out.println("No stock available.");
		} else {
			for (Medicine m : stockList) {
				System.out.println(m);
			}
		}

		System.out.println("\n--- Registered Customers ---");
		if (customerList.isEmpty()) {
			System.out.println("No customers registered.");
		} else {
			for (Customer c : customerList) {
				System.out.println(c);
			}
		}

		System.out.println("\n--- Generated Bills ---");
		if (billList.isEmpty()) {
			System.out.println("No bills generated yet.");
		} else {
			for (Bill b : billList) {
				System.out.println(b);
			}
		}
	}

	// Helper methods for searching objects by ID
	private Customer findCustomerById(int id) {
		for (Customer c : customerList) {
			if (c.getCustomerId() == id) {
				return c;
			}
		}
		return null;
	}

	private Medicine findMedicineById(int id) {
		for (Medicine m : stockList) {
			if (m.getMedicineId() == id) {
				return m;
			}
		}
		return null;
	}
}