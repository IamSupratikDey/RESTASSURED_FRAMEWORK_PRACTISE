package com.api.endpoints;
import com.api.payloads.User;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;


public class UserEndpoints {

    private static final RequestSpecification requestSpec = new RequestSpecBuilder()
            .setBaseUri(Routes.base_url)
            .setContentType(ContentType.JSON)
            .addHeader("Accept", "application/json")
            .build();

    public static  Response getUser()
   {
       return RestAssured.given().spec(requestSpec).when().get("/user");
   }
    public static Response createUser(User user) {
        return given()
                .spec(requestSpec)
                .body(user)
                .when()
                .post("/user");
    }

    public static Response getUserById(String userId)
    {
        return given().spec(requestSpec)
                .pathParam("userId",userId)
                .when()
                .get("/users");
    }

}
