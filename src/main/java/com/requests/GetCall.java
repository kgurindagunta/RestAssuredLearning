package com.requests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import java.util.Map;

public class GetCall {

    @Test
    public  static void getCallRequest(){
        given().header("Content-type", ContentType.JSON).pathParam("id", 50)
                .when().get("http://localhost:3000/Employees/{id}").prettyPrint();

    }

}
