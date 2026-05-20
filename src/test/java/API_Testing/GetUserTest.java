package API_Testing;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetUserTest {

	public static void main(String[] args) {

		given().when().get("https://fakestoreapi.com/products").then().statusCode(200).log().status();

		given().when().get("https://fakestoreapi.com/products/2").then().statusCode(200)
				.body("title", containsString("Mens Casual Premium Slim Fit T-Shirts ")).log().body();


	}

}
