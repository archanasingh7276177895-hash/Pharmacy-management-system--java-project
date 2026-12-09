import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		System.out.println("------ Welcome to Pharmacy Management System ------\n");
		Scanner sc = new Scanner(System.in);
		PharmacyOperation operation = new PharmacyOperation();

		while (true) {
			System.out.println("\n1. Add new stock");
			System.out.println("2. Add Customer details");
			System.out.println("3. Edit customer details");
			System.out.println("4. Remove customer details");
			System.out.println("5. Generate Bill");
			System.out.println("6. View all stock, customers & bills");
			System.out.println("7. Enter 'Q' to exit");

			System.out.print("Enter your choice: ");
			String choice = sc.next();

			if (choice.equalsIgnoreCase("q")) {
				System.out.println("Exiting from the system. Thank you for visiting....!!!");
				break;
			}

			switch (choice) {
			case "1":
				operation.addStock(sc);
				break;

			case "2":
				operation.addCustomer(sc);
				break;

			case "3":
				operation.editCustomer(sc);
				break;

			case "4":
				operation.removeCustomer(sc);
				break;

			case "5":
				operation.generateBill(sc);
				break;

			case "6":
				operation.viewAllRecords();
				break;

			default:
				System.out.println("Invalid choice. Please select option from [1-6] or 'Q' to exit.");
				break;
			}
		}

		sc.close();
	}
}