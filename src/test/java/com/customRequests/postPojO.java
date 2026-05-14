package com.customRequests;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class postPojO {

    @Test
    public void postWithPojo(){

        MarksPojo pojo1 = new MarksPojo(80,90,95);
        MarksPojo pojo2 = new MarksPojo(80,70,89);

      // List<MarksPojo> pojo = new ArrayList<>();
        List<MarksPojo> pojo =Arrays.asList(pojo1,pojo2);
//        pojo.add(pojo1);
//        pojo.add(pojo2);
        PostPojOCreation pojoCall = new PostPojOCreation("Ajay",35,100000,true,pojo);

        Response response= given().header("Content-Type", ContentType.JSON).body(pojoCall)
                .when().post("http://localhost:3000/Employees/");

       response.prettyPrint();
       
    }


}
