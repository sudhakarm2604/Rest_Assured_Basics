package API_Testing;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CreateNewProduct {

	@Test
	public void createproduct() {
		String body = " \r\n" + "{\r\n" + "    \"id\": 9,\r\n"
				+ "    \"title\": \"Mens Casual Premium Slim Fit T-Shirts \",\r\n" + "    \"price\": 22.3,\r\n"
				+ "    \"description\": \"Slim-fitting style, contrast raglan long sleeve, three-button henley placket, light weight & soft fabric for breathable and comfortable wearing. And Solid stitched shirts with round neck made for durability and a great fit for casual fashion wear and diehard baseball fans. The Henley style round neckline includes a three-button placket.\",\r\n"
				+ "    \"category\": \"men's clothing\",\r\n"
				+ "    \"image\": \"https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_t.png\",\r\n"
				+ "    \"rating\": {\r\n" + "        \"rate\": 4.1,\r\n" + "        \"count\": 259\r\n" + "    }\r\n"
				+ "}\r\n" + " ";

		// given().contentType("application/json").body(body).when().post("https://fakestoreapi.com/products").then().statusCode(201).log().status();

		// given().when().get("https://fakestoreapi.com/products").then().statusCode(200).log().body();

		// given().contentType("application/json").body(body).when().put("https://fakestoreapi.com/products/3").then().log().body();

		// given().when().delete("https://fakestoreapi.com/products/2").then().statusCode(200).time(lessThan(2000L));

		Response response = given()

				.when().get("https://fakestoreapi.com/products/5");

		String name = response.jsonPath().getString("id");

		System.out.println(name);

	}

}
