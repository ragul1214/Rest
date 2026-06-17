import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.*;
public class RestClass {
	public static void main(String[] args) {
		RestAssured.baseURI="https://jsonplaceholder.typicode.com/";
				
		Response response=RestAssured.given().when().get("/users").then().statusCode(200).extract().response();
		System.out.println(response.asString());
	}

}
