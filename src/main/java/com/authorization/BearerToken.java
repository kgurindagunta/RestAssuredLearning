package com.authorization;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class BearerToken {

    @Test
    public void testBearer(){

        Map<String,String> map = new HashMap<>();
        map.put("name", "Kiran2 G");
        map.put("email","test@test2.example");
        map.put("gender", "male");
        map.put("status", "active");

       Response response= RestAssured.given().baseUri("https://gorest.co.in/public/v2/users")
                .contentType(ContentType.JSON).header("Authorization", "Bearer aafb2cf76b81738bdc2e90e898b3252eaf75f07415d28e68f18934f9756e1b96")
                       .body(map).post();



       response.prettyPrint();
      String str = response.getBody().jsonPath().toString();
        System.out.println(str);
        System.out.println((String) response.jsonPath().get("name"));
    }


}