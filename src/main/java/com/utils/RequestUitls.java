package com.utils;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class RequestUitls {

    public static RequestSpecification getRequest(){

        return given().baseUri("http://localhost:3000").log().all();


    }

    public static RequestSpecification postRequest(){

        return getRequest().header("Content-Type", ContentType.JSON);

    }
}
