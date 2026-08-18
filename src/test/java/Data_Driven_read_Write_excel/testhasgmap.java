package Data_Driven_read_Write_excel;

public class testhasgmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	/*	1. Storing Test Data (Most Common)

		Instead of hardcoding values, you can store test data in a HashMap.

		HashMap<String, String> loginData = new HashMap<>();

		loginData.put("username", "admin");
		loginData.put("password", "admin123");

		driver.findElement(By.id("username"))
		      .sendKeys(loginData.get("username"));

		driver.findElement(By.id("password"))
		      .sendKeys(loginData.get("password"));

		Use case: Login credentials, user details, address, etc.

		2. Storing Locators

		You can store locator values in a HashMap.

		HashMap<String, By> elements = new HashMap<>();

		elements.put("username", By.id("username"));
		elements.put("password", By.id("password"));
		elements.put("loginBtn", By.id("login"));

		driver.findElement(elements.get("username")).sendKeys("admin");
		driver.findElement(elements.get("password")).sendKeys("admin123");
		driver.findElement(elements.get("loginBtn")).click();

		Benefit: Easy maintenance if locators change.

		3. Environment URLs
		HashMap<String, String> env = new HashMap<>();

		env.put("QA", "https://qa.example.com");
		env.put("UAT", "https://uat.example.com");
		env.put("PROD", "https://prod.example.com");

		driver.get(env.get("QA"));

		Use case: Running the same suite against multiple environments.

		4. Expected UI Values
		HashMap<String, String> expected = new HashMap<>();

		expected.put("Title", "Dashboard");
		expected.put("Welcome", "Welcome Admin");

		String actualTitle = driver.getTitle();

		Assert.assertEquals(actualTitle, expected.get("Title"));
		5. Reading Excel Data

		Suppose an Excel row contains:

		Username	Password	Role
		admin	admin123	Admin

		Convert it into a HashMap.

		HashMap<String, String> user = new HashMap<>();

		user.put("Username", "admin");
		user.put("Password", "admin123");
		user.put("Role", "Admin");

		Now you can access values by column name:

		user.get("Username");
		user.get("Password");

		This is more readable than using array indexes.

		6. Storing Multiple Users
		HashMap<String, String> users = new HashMap<>();

		users.put("Admin", "admin123");
		users.put("Manager", "manager123");
		users.put("Employee", "emp123");

		System.out.println(users.get("Manager"));
		Interview Answer

		Question: Where have you used HashMap in your Selenium framework?

		Answer:

		"In my Selenium framework, I have used HashMap mainly for storing test data in key-value pairs, such as usernames, passwords, URLs, and expected values. I also use it to map environment URLs (QA, UAT, PROD) and to store element locators for easier maintenance. When reading data from Excel, I convert each row into a HashMap<String, String> so that values can be accessed using column names instead of indexes, making the framework more readable and maintainable."

		Why HashMap?
		Fast retrieval using keys (O(1) average time complexity)
		Improves code readability
		Reduces hardcoding
		Makes data-driven frameworks easier to maintain

		These are the most common practical uses of HashMap in Selenium automation frameworks and are frequently discussed in QA automation interviews.
	*/}

}
