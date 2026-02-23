package com.api.endpoints;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;


public class DemoBankBaseTest {

    protected String base_URI = "https://api.demo-bank.com";
    protected String sessionId ;

    @BeforeClass
    public void loginAndStoreSessionCookie()
    {
        RestAssured.baseURI = base_URI;

        String loginBody = """
            {
              "username": "test.user",
              "password": "Test@123"
            }
            """;

        Response loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(loginBody)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract().response();
        sessionId = loginResponse.getCookie("session_id");

        Assert.assertNotNull(sessionId, "Session cookie must not be null after login");



    }
}
