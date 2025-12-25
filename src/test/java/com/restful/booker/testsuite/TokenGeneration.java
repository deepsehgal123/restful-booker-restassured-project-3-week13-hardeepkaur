package com.restful.booker.testsuite;

import com.restful.booker.model.AuthPojo;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Test;

public class TokenGeneration {

        @Test
        public void tokenGeneration(){
            RestAssured.baseURI="https://restful-booker.herokuapp.com";
            RestAssured.basePath="/auth";
            AuthPojo authPojo = new AuthPojo();
            authPojo.setUsername("admin");
            authPojo.setPassword("password123");
            Response response = SerenityRest.given()
                    .header("Content-Type", "application/json")
                    .when()
                    .body(authPojo)
                    .post();
            response.then().log().all().statusCode(200);
        }
    }

