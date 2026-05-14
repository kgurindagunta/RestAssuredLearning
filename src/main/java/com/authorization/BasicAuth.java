package com.authorization;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class BasicAuth {

    @Test
    public void basicAuthHeader(){
      Response response= RestAssured.given().baseUri("https://postman-echo.com").header("Authorization", "Basic cG9zdG1hbjpwYXNzd29yZA==")
                .basePath("basic-auth").get();

      response.prettyPrint();
    }

    @Test
    public void basicAuth(){
        Response response= RestAssured.given().baseUri("https://postman-echo.com")
                .auth().digest("postman", "password").get("digest-auth");

        response.prettyPrint();

        System.out.println(response.getStatusCode());

        System.out.println(response.getStatusLine());

       Headers head = response.headers();

       for(Header h: head){
           System.out.println(h.getName() +": " +h.getValue());

       }
    }


}
