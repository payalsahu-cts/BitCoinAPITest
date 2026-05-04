package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BitcoinStatusCodeTest {

    @BeforeClass
    public void setup() {
        // Disable SSL certificate validation (for corporate proxy environments)
        RestAssured.useRelaxedHTTPSValidation();
    }

    // Hands-On 1: Valid endpoint → expects 200
    @Test
    public void verifyStatusCode200() {
        Response response = RestAssured
                .given()
                .log().all()
                .when()
                .get("https://httpbin.org/status/200")
                .then()
                .log().all()
                .extract().response();

        int actualStatusCode = response.getStatusCode();
        System.out.println("Actual Status Code: " + actualStatusCode);

        Assert.assertEquals(actualStatusCode, 200,
                "Expected 200 but got: " + actualStatusCode);
    }

    // Hands-On 2: Invalid endpoint → expects 404
    @Test
    public void verifyStatusCode404() {
        Response response = RestAssured
                .given()
                .log().all()
                .when()
                .get("https://httpbin.org/status/404")
                .then()
                .log().all()
                .extract().response();

        int actualStatusCode = response.getStatusCode();
        System.out.println("Actual Status Code: " + actualStatusCode);

        Assert.assertEquals(actualStatusCode, 404,
                "Expected 404 but got: " + actualStatusCode);
    }
}