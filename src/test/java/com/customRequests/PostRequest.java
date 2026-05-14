package com.customRequests;

import com.utils.APIUtils;
import com.utils.RequestUitls;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PostRequest {

    @Test
    public void postCall(){

        Map<String,Object>map = new HashMap<>();
        map.put("name", "Ambani");
        map.put("age",55);
        map.put("salary", 70000000);
        map.put("Married", true);

       Response response= given().header("Content-type", ContentType.JSON).body(map).log().all()
                .when().post("http://localhost:3000/Employees/");

       response.prettyPrint();

        JSONObject obj = new JSONObject();
        obj.put("name", "Adani");
        obj.put("age",51);
        obj.put("salary", 50000000);
        obj.put("Married", true);
    }

    @Test
    public void postWithJsonObject(){

        JSONObject obj = new JSONObject();
        obj.put("name", "Adani");
        obj.put("age",51);
        obj.put("salary", 50000000);
        obj.put("Married", true);

        Response response = given().header("content-type", ContentType.JSON).body(obj.toString()).
                when().post("http://localhost:3000/Employees/");

        response.prettyPrint();
    }

    @Test
    public void complexJson(){

        Map<String,Object>map = new HashMap<>();
        map.put("name", "Narayana murthy");
        map.put("age",70);
        map.put("salary", 30000000);
        map.put("Married", true);

        List<String> degreeList = new ArrayList<>();
        degreeList.add("MBA");
        degreeList.add("FBA");

        map.put("degress", degreeList);

        List<Map<String,Integer>> marks = new ArrayList<>();

        Map<String,Integer> marksMap10th = new HashMap<>();

        marksMap10th.put("Maths", 80);
        marksMap10th.put("Science", 70);
        marksMap10th.put("Socail", 90);

        Map<String,Integer> marksMap12th = new HashMap<>();

        marksMap12th.put("Maths", 90);
        marksMap12th.put("Science", 90);
        marksMap12th.put("Socail", 95);

        marks.add(marksMap10th);
        marks.add(marksMap12th);

        map.put("marks", marks);

        Response response = given().header("content-type", ContentType.JSON).body(map).
                when().post("http://localhost:3000/Employees/");

        response.prettyPrint();
    }

    @Test
    public void getCallFromUtils(){
       Response response= RequestUitls.getRequest().when().get("/Employees");
       response.prettyPrint();
    }

    @Test
    public void postFromUtils(){
        String resource = APIUtils.readJsonAsString(String.valueOf(new File(System.getProperty("user.dir")+"/test.json")));
        System.out.println("The resource is:" +resource);
       Response response= RequestUitls.postRequest().body(resource).when().post("/Employees");
       response.prettyPrint();
    }




}
