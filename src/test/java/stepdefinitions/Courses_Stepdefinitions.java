package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.HashMap;

public class Courses_Stepdefinitions {

    private Response response;
    private HashMap<String, Object> requestBody;




    @And("api kullanicisi updateCourse  icin request body hazırlar")
    public void apiKullanicisiUpdateCourseIcinRequestBodyHazırlar() {
        requestBody = new HashMap<>();
        requestBody.put("duration", 150);
        requestBody.put("capacity", null);
        requestBody.put("price", null);
        requestBody.put("title", null);


    }
}
