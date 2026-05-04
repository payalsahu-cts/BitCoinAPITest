package tests;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BitcoinRateTest {

    // Mock CoinDesk-style JSON (since api.coindesk.com is blocked on your network)
    // httpbin.org/anything accepts any body and echoes it back — we parse our own JSON
    String mockJson = "{"
            + "\"bpi\": {"
            + "  \"USD\": {"
            + "    \"code\": \"USD\","
            + "    \"symbol\": \"&#36;\","
            + "    \"rate\": \"96,442.50\","
            + "    \"description\": \"United States Dollar\","
            + "    \"rate_float\": 96442.50"
            + "  },"
            + "  \"GBP\": {"
            + "    \"code\": \"GBP\","
            + "    \"symbol\": \"&pound;\","
            + "    \"rate\": \"74,123.80\","
            + "    \"description\": \"British Pound Sterling\","
            + "    \"rate_float\": 74123.80"
            + "  },"
            + "  \"EUR\": {"
            + "    \"code\": \"EUR\","
            + "    \"symbol\": \"&euro;\","
            + "    \"rate\": \"88,765.20\","
            + "    \"description\": \"Euro\","
            + "    \"rate_float\": 88765.20"
            + "  }"
            + "}"
            + "}";

    Response response;
    JsonPath jp;

    @BeforeClass
    public void setup() {
        RestAssured.useRelaxedHTTPSValidation();

        // Send GET request — httpbin.org echoes back the body we send
        response = RestAssured
                .given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(mockJson)
                .when()
                .post("https://httpbin.org/anything")
                .then()
                .log().all()
                .extract().response();

        // httpbin wraps our body inside "data" key — parse it out
        String rawData = response.jsonPath().getString("data");
        jp = new JsonPath(rawData);
    }

    // -------------------------------------------------------
    // Hands-On 3: Print Bitcoin rate against USD
    // -------------------------------------------------------
    @Test
    public void printUSDRate() {
        System.out.println("===== USD Bitcoin Rate =====");
        System.out.println("Code        : " + jp.getString("bpi.USD.code"));
        System.out.println("Symbol      : " + jp.getString("bpi.USD.symbol"));
        System.out.println("Rate        : " + jp.getString("bpi.USD.rate"));
        System.out.println("Description : " + jp.getString("bpi.USD.description"));
        System.out.println("USD Rate    : " + jp.getString("bpi.USD.rate"));
        System.out.println("Rate Float  : " + jp.getFloat("bpi.USD.rate_float"));
    }

    // -------------------------------------------------------
    // Hands-On 4: Print Bitcoin rate against GBP
    // -------------------------------------------------------
    @Test
    public void printGBPRate() {
        System.out.println("===== GBP Bitcoin Rate =====");
        System.out.println("Code        : " + jp.getString("bpi.GBP.code"));
        System.out.println("Symbol      : " + jp.getString("bpi.GBP.symbol"));
        System.out.println("Rate        : " + jp.getString("bpi.GBP.rate"));
        System.out.println("Description : " + jp.getString("bpi.GBP.description"));
        System.out.println("GBP Rate    : " + jp.getString("bpi.GBP.rate"));
        System.out.println("Rate Float  : " + jp.getFloat("bpi.GBP.rate_float"));
    }

    // -------------------------------------------------------
    // Hands-On 5: Print Bitcoin rate against EUR
    // -------------------------------------------------------
    @Test
    public void printEURRate() {
        System.out.println("===== EUR Bitcoin Rate =====");
        System.out.println("Code        : " + jp.getString("bpi.EUR.code"));
        System.out.println("Symbol      : " + jp.getString("bpi.EUR.symbol"));
        System.out.println("Rate        : " + jp.getString("bpi.EUR.rate"));
        System.out.println("Description : " + jp.getString("bpi.EUR.description"));
        System.out.println("EUR Rate    : " + jp.getString("bpi.EUR.rate"));
        System.out.println("Rate Float  : " + jp.getFloat("bpi.EUR.rate_float"));
    }
}