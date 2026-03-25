package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import utilities.InstuLearnAPI_Utilities.InstuLearnAPI_Methods;

import java.util.HashMap;

public class US048CouponPostSteps {

    private Response response;
    private HashMap<String, Object> requestBody;
    private String exceptionMessage;
    private static int createdCouponId;
    private static String deletedCouponId;


    @Then("api kullanicisi addCoupon icin request body hazırlar")
    public void apiKullanicisiAddCouponIcinRequestBodyHazırlar() {

        requestBody = new HashMap<>();
        requestBody.put("title", "virtual coupon");
        requestBody.put("discount_type", "percentage");
        requestBody.put("source", "course");
        requestBody.put("code", "TST" + System.currentTimeMillis());
        requestBody.put("percent", 15);
        requestBody.put("amount", 10);
        requestBody.put("max_amount", 200);
        requestBody.put("minimum_order", 1);
        requestBody.put("count", 50);
        requestBody.put("product_type", "all");
        requestBody.put("for_first_purchase", 0);
        requestBody.put("expired_at", "2024-12-31");
    }


    @And("api kullanicisi {string} request gonderir ve donen response'i kaydeder.")
    public void apiKullanicisiRequestGonderirVeDonenResponseIKaydeder(String httpMethod) {
        response = InstuLearnAPI_Methods.sendRequest(httpMethod, requestBody);

    }


    @And("api kullanicisi olusturulan CouponID degerini kayt eder")
    public void apiKullanicisiOlusturulanCouponIDDegeriniKaytEder() {
        JsonPath jsonPath = response.jsonPath();
        createdCouponId = jsonPath.getInt("Added Coupon ID");
        System.out.println("Oluşturulan Kupon ID: " + createdCouponId);
    }

    @Then("api kullanıcısı daha once olusturulan codeNumber ile requestBody hazirlar")
    public void apiKullanıcısıDahaOnceOlusturulanCodeNumberIleRequestBodyHazirlar() {
        requestBody = new HashMap<>();
        requestBody.put("title", "Duplicate Code Coupon");
        requestBody.put("discount_type", "percentage");
        requestBody.put("source", "course");
        requestBody.put("code", "322"); // buradaki değer mutlaka get sorgusundan sonra guncellenmeli
        requestBody.put("percent", 10);
        requestBody.put("amount", 5);
        requestBody.put("max_amount", 100);
        requestBody.put("minimum_order", 1);
        requestBody.put("count", 20);
        requestBody.put("product_type", "all");
        requestBody.put("for_first_purchase", 0);
        requestBody.put("expired_at", "2024-12-31");

    }


    @Then("api kullanicisi addCourse icin request body hazırlar")
    public void apiKullanicisiAddCourseIcinRequestBodyHazırlar() {

        requestBody = new HashMap<>();
        requestBody.put("type", "virtual coupon");
        requestBody.put("private", "0");
        requestBody.put("slug", "course görmek güzeldir");
        requestBody.put("start_date", " 2025-11-25" );
                requestBody.put("duration", 40 );
                        requestBody.put("timezone", "America/New_York");
        requestBody.put("thumbnail", "/store/1/product-management-.jpg");
        requestBody.put("image_cover", "/store/1/product-management.jpg");
        requestBody.put("support", 1);
        requestBody.put("certificate", 0);
        requestBody.put("downloadable", 1);
        requestBody.put("partner_instructor", 0);
    }
}
