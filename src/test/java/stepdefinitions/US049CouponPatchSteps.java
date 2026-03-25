package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import utilities.InstuLearnAPI_Utilities.InstuLearnAPI_Methods;

import java.util.HashMap;

import static org.junit.Assert.assertEquals;

public class US049CouponPatchSteps {

    private Response response;
    private HashMap<String, Object> requestBody;
    private String exceptionMessage;
    private static int createdCouponId;
    private static String deletedCouponId;


    @And("api kullanicisi updateCoupon  icin request body hazırlar")
    public void apiKullanicisiUpdateCouponIcinRequestBodyHazırlar() {
        requestBody = new HashMap<>();
        requestBody.put("title", "Test Coupon Updated");
        requestBody.put("discount_type", "percentage");
        requestBody.put("source", "course");
        requestBody.put("percent", 5);
        requestBody.put("amount", 10);
        requestBody.put("max_amount", 200);
        requestBody.put("minimum_order", 1);
        requestBody.put("count", 50);
        requestBody.put("product_type", "all");
        requestBody.put("for_first_purchase", 0);
    }

    @Then("api kullanicisi bos response body hazirlar")
    public void apiKullanicisiBosResponseBodyHazirlar() {
        requestBody = new HashMap<>();
        // Altı dolu degil
    }

    @And("api kullanicisi response body'deki {string} bilgisinin {int} oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiBilgisininOldugunuDogrular(String key, Integer expectedValue) {

        JsonPath jsonPath = response.jsonPath();
        Integer actualValue = jsonPath.getInt(key);
        assertEquals(key + " değeri eşleşmiyor!", expectedValue, actualValue);

    }

    @Then("api kullanicisi path param id ile response id'nin eşleştiğini doğrular")
    public void apiKullanicisiPathParamIdIleResponseIdNinEslestiginiDogrular() {
        InstuLearnAPI_Methods.assertPathParam("data.id");


    }

    @And("api kullanicisi Patch den donen {string} yi kayt eder")
    public void apiKullanicisiPatchDenDonenYiKaytEder(String upDateId) {

        JsonPath jsonPath = response.jsonPath();
        int updatedCouponId = jsonPath.getInt("Updated Coupon ID");
        System.out.println("Güncellenen Kupon ID: " + updatedCouponId);

    }

    @Then("api kullanicisi guncellenen Coupon bilgilerini kayt eder")
    public void apiKullanicisiGuncellenenCouponBilgileriniKaytEder() {
        JsonPath jsonPath = response.jsonPath();
        int updatedCouponId = jsonPath.getInt("Updated Coupon ID");
        InstuLearnAPI_Methods.pathParam("api/coupon/" + updatedCouponId);
        response = InstuLearnAPI_Methods.sendRequest("GET", null);

    }

    @And("api kullanicisi Coupon bilgilerinin guncellendigini dogrular")
    public void apiKullanicisiCouponBilgilerininGuncellendiginiDogrular() {
        JsonPath jsonPath = response.jsonPath();
        String actualTitle = jsonPath.getString("data.title");
        assertEquals("Kupon title güncellenmemiş!", "Test Coupon Updated", actualTitle);
    }

    @And("api kullanicisi donen Delete sorugusnun sonucunu kayt eder")
    public void apiKullanicisiDonenDeleteSorugusnunSonucunuKaytEder() {

        JsonPath jsonPath = response.jsonPath();
        deletedCouponId = jsonPath.getString("Deleted Coupon ID");
        System.out.println("Silinen Kupon ID: " + deletedCouponId);

    }

    @And("api kullanicisi Coupon un silindigini dogrular")
    public void apiKullanicisiCouponUnSilindiginiDogrular() {

        InstuLearnAPI_Methods.pathParam("api/coupon/" + deletedCouponId);
        Response getResponse = InstuLearnAPI_Methods.sendRequest("GET", null);

        getResponse.then().assertThat().statusCode(203);

        JsonPath getJsonPath = getResponse.jsonPath();
        assertEquals("Remark 'failed' olmalı", "failed", getJsonPath.getString("remark"));
        assertEquals("Message doğru olmalı", "There is not coupon for this id.", getJsonPath.getString("message"));


    }
}
