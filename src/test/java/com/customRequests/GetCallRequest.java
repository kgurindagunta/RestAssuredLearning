package com.customRequests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetCallRequest {

    @Test
    public  static void getCallRequest(){
       Response response = given().header("Content-type", ContentType.JSON).pathParam("id", "f10c").log().all()
                .when().get("http://localhost:3000/Employees/{id}");

       response.prettyPrint();

       response.jsonPath().getList("name");
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());


    }

    @Test
    public  static void getCallRequestNew(){
        Response response = given().header("Content-type", ContentType.JSON)
                .when().get("http://localhost:3000/Employees/");

        response.prettyPrint();

        System.out.println(response.jsonPath().getList("name"));
        System.out.println(response.getStatusLine());
        System.out.println(response.getStatusCode());
        //response.as(MarksPojo.class);


    }

    @Test
    public static void getWithBaseURI(){

        Response response =testGet().when().get("Employees/");
        //response.jsonPath();

        response.prettyPrint();
    }


    public static RequestSpecification testGet(){
       return  given().baseUri("http://localhost:3000/").log().all();
    }





}
