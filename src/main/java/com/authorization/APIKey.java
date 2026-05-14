package com.authorization;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class APIKey {

    @Test
    public void testAPIKey(){
        Response response =RestAssured.given().header("x-api-key:", "3QvLe8rQQEhWI2JPC2ThmGfWXpX8eQiJ837lLWLl").get("https://api.nasa.gov/planetary/apod/");

        response.prettyPrint();
    }
}
