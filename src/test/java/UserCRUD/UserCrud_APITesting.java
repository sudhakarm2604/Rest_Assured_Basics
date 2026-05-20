package UserCRUD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class UserCrud_APITesting {

	@Test(priority = 1)
	public void getUsers() {

		given().when().get("http://localhost:8081/users").then().statusCode(200).log().body();

		System.out.println("Get all Users");

	}

	@Test(priority = 2)
	public void createUser() {

		String body = " {\r\n" + "        \"email\": \"test9@yopmail.com\",\r\n" + "        \"name\": \"Tes1\",\r\n"
				+ "        \"phoneNo\": 12345\r\n" + "}\r\n" + "   ";

		given().contentType("application/json").body(body).post("http://localhost:8081/users").then().statusCode(200)
				.log().body();
		System.out.println("New User Created");

	}

	@Test(priority = 3)
	public void updateUser() {
		String body = "{\r\n" + "    \"email\": \"test17@yopmail.com\",\r\n" + "    \"id\":17,\r\n"
				+ "    \"name\": \"Test17\",\r\n" + "    \"phoneNo\": 12345\r\n" + "}";
		given().contentType("application/json").body(body).put("http://localhost:8081/users/17").then().statusCode(200)
				.log().body();

		System.out.println("User was updated ");

	}

	@Test(priority = 4)
	public void deleteUser() {

		given().when().delete("http://localhost:8081/users/5").then().statusCode(200);

		System.out.println("user was deleted ");

	}

}
