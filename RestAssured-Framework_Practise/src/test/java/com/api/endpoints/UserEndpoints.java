package com.api.endpoints;
import com.api.payloads.User;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserEndpoints {

    private static RequestSpecification getRequestSpec()
    {
        return new RequestSpecBuilder()
                .setBaseUri(Routes.base_url)
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();
    }
}
