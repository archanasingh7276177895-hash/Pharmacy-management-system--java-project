public class Customer {

	private int customerId;
	private String name;
	private int age;
	private String contact;
	private char gender;

	public Customer(int customerId, String name, int age, String contact, char gender) {
		this.customerId = customerId;
		this.name = name;
		this.age = age;
		this.contact = contact;
		this.gender = gender;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "ID: " + customerId + "," + "  Name: " + name +","+ " Age: " + age +","
				+ "  Contact: " + contact +","+ " Gender: " + gender;
	}
}