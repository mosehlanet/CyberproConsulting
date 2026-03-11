import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ApiChallenge {
    RequestSpecification requestSpecification = null;
    Response response = null;
    String endpointUrl = "https://jsonplaceholder.typicode.com";

    @BeforeMethod
    public void setupSpec(){
        requestSpecification = given()
                .accept(ContentType.JSON)
                .relaxedHTTPSValidation()
                .baseUri(endpointUrl);
    }

    @Test
    public void validateUserApi() {
        //Endpoint: https://jsonplaceholder.typicode.com/users/1

        // INTERVIEW TASK:
        // 1. Send a GET request to the endpoint
        response = given()
                .spec(requestSpecification)
                .contentType(ContentType.JSON)
                .when().log().all()
                .get("/users/1").prettyPeek();
        // 2. Validate the Status Code is 200
        Assert.assertEquals(response.statusCode(),200,"Expected success status with status code 200");
        // 3. Extract and print the "email" field from the response
        System.out.println("\"Email\" : "+response.path("email").toString());
    }
}
