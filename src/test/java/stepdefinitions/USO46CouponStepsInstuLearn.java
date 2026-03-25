package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.junit.Assert;
import utilities.InstuLearnAPI_Utilities.InstuLearnApiStepsBase;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class USO46CouponStepsInstuLearn extends InstuLearnApiStepsBase {

    public static final String USER_MAIL = "ahmet@instulearn.com";
    public static final String USER_PASSWORD = "Instu2025!";
    public static final String BASE_URL = "https://qa.instulearn.com";
    public static final String TOKEN = "14299|9YBK29ETTSKDojtYUbBi01P7qdNR7LKe7DIpbl9X";
    public static final String INVALID_TOKEN = "14299|9YBK29ETTSKDojtYUbBi";

    RequestSpecification spec;
    private JSONObject requestBody;
    // 'response' değişkeni artık ApiStepsBase'den miras alınıyor.

    @Given("Api kullanicisi baseUrl olusturur")
    public void api_kullanicisi_base_url_olusturur() {
        spec = new RequestSpecBuilder().setBaseUri(BASE_URL).build();
    }

    @Given("Api kullanicisi coupons icin parametre olusturur")
    public void api_kullanicisi_coupons_icin_parametre_olusturur() {
        // Path parametrelerini ekliyoruz
        spec.pathParams("pp1", "api", "pp2", "coupons");
    }

    @When("Api kullanicisi get sorgusu yapar")
    public void api_kullanicisi_get_sorgusu_yapar() {
        response = given()
                .spec(spec)
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("x-api-key", "1234")
                .header("Authorization", "Bearer " + TOKEN)
                .when()
                .get("/{pp1}/{pp2}");
        response.prettyPrint();
    }

    @When("Api kullanicisi Id'si {int} olan coupon icin bir get sorgusu yapar")
    public void apiKullanicisiIdSiOlanCouponIcinBirGetSorgusuYapar(int id) {

       // int id = 1995;
        spec.pathParams("pp1", "api", "pp2", "coupon", "pp3", id); // "coupons" -> "coupon" olarak düzeltildi
        response = given()
                .spec(spec)
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("x-api-key", "1234")
                .header("Authorization", "Bearer " + TOKEN)
                .when()
                .get("/{pp1}/{pp2}/{pp3}");
        response.prettyPrint();
    }

    @Then("Api kullanicisi coupons sorgusu icin donen statusCode degerini dogrular")
    public void apiKullanicisiCouponsSorgusuIcinDonenStatusCodeDegeriniDogrular() {
        Assert.assertEquals("Status code 200 olmalıydı.", 200, response.getStatusCode());
    }

    @Then("Api kullanicisi coupons sorgusu icin donen remark bilgisini dogrular")
    public void apiKullanicisiCouponsSorgusuIcinDonenRemarkBilgisiniDogrular() {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals("Response body'deki 'remark' alanı 'success' olmalıydı.", "success", jsonPath.getString("remark"));
    }

    @Then("donen status code degerinin {int} oldugunu dogrular")
    public void donenStatusCodeDegerininOldugunuDogrular(int statusCode) {
        Assert.assertEquals(statusCode, response.getStatusCode());
    }

    @Then("response body'deki {string} degerinin {int} oldugunu dogrular")
    public void responseBodydekiDegerininOldugunuDogrular(String path, int expectedValue) {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(expectedValue, jsonPath.getInt(path));
    }

    @Then("response body'deki {string} degerinin {string} oldugunu dogrular")
    public void responseBodydekiDegerininOldugunuDogrular(String path, String expectedValue) {
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(expectedValue, jsonPath.getString(path));
    }

    @Then("response body'deki degerlerin asagidaki gibi oldugunu dogrular:")
    public void responseBodydekiDegerlerinAsagidakiGibiOldugunuDogrular(DataTable dataTable) {
        validateResponseWithDataTable(response, dataTable);
    }

    @When("Api kullanicisi gecersiz token bilgisi ile get sorgusu yapar")
    public void apiKullanicisiGecersizTokenBilgisiIleGetSorgusuYapar() {

        response = given()
                .spec(spec)
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("x-api-key", "1234")
                .header("Authorization", "Bearer " + INVALID_TOKEN)
                .when()
                .get("/{pp1}/{pp2}");
        response.prettyPrint();


    }



    @Then("Api kullanicisi invalidToken icin donen statusCode {int} oldugunu dogrular")
    public void apiKullanicisiInvalidTokenIcinDonenStatusCodeOldugunuDogrular(int errorCode) {
        // Kullanici donen status code 401 oldugunu dogrular
        // errorCode degeri future icinden geliyor.
        Assert.assertEquals(errorCode, response.getStatusCode());

    }

    @Then("Api kullanicisi invalidToken icin donen message bilgisinin {string} oldugunu dogrular")
    public void apiKullanicisiInvalidTokenIcinDonenMessageBilgisininOldugunuDogrular(String undefined) {

        // Unauthenticated = undefined

        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(undefined, jsonPath.getString("message"));
    }

    @And("kupon eklemek icin asagidaki body'i hazirlar:")
    public void kuponEklemekIcinAsagidakiBodyiHazirlar(DataTable dataTable) {
        requestBody = new JSONObject();
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : data) {
            String key = row.get("key");
            Object value = coerce(row.get("value")); // String'leri doğru tipe çevirir (sayı, boolean vb.)
            requestBody.put(key, value);
        }
        System.out.println("Hazirlanan Request Body: " + requestBody);
    }

    @When("Api kullanicisi yeni bir kupon eklemek icin POST request gonderir")
    public void apiKullanicisiYeniBirKuponEklemekIcinPOSTRequestGonderir() {
        spec.pathParams("pp1", "api", "pp2", "addCoupon");

        response = given()
                .spec(spec)
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("x-api-key", "1234")
                .header("Authorization", "Bearer " + TOKEN)
                .body(requestBody.toString())
                .when()
                .post("/{pp1}/{pp2}");

        response.prettyPrint();
    }

    @When("Api kullanicisi bos bir body ile kupon eklemek icin POST request gonderir")
    public void apiKullanicisiBosBirBodyIleKuponEklemekIcinPOSTRequestGonderir() {
        spec.pathParams("pp1", "api", "pp2", "addCoupon");

        response = given()
                .spec(spec)
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .header("x-api-key", "1234")
                .header("Authorization", "Bearer " + TOKEN)
                .body("{}") // Kasıtlı olarak boş bir JSON body gönderiyoruz
                .when()
                .post("/{pp1}/{pp2}");

        response.prettyPrint();
    }



}
