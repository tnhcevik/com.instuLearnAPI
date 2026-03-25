package stepdefinitions;

import InstuLearnhooks.InstuLearnHooksAPI;
import io.cucumber.java.en.*;
import io.restassured.path.json.JsonPath;
import org.json.JSONObject;
import org.junit.Assert;
import utilities.InstuLearnAPI_Utilities.InstuLearnAPI_Methods;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class Product_Stepdefinitions {

    JsonPath jsonPath;
    JSONObject jsonObjectBody = new JSONObject();
    int addedProductId;
    int updatedProductID;
    int deletedProductId;


    // ******************************************** US021 ********************************************************************************************************************************************************************

    @Given("api kullanicisi {string} token ile base url olusturur.")
    public void api_kullanicisi_token_ile_base_url_olusturur(String userType) {
        InstuLearnHooksAPI.setUpApi(userType);
    }

    @Given("api kullanicisi {string} path parametrelerini olusturur.")
    public void api_kullanicisi_path_parametrelerini_olusturur(String pathParam) {

        if (pathParam.contains("{id}")) {

            if (updatedProductID != 0) {
                pathParam = pathParam.replace("{id}", String.valueOf(updatedProductID));
            } else if (addedProductId != 0) {
                pathParam = pathParam.replace("{id}", String.valueOf(addedProductId));
            } else if (deletedProductId != 0){
                pathParam = pathParam.replace("{id}", String.valueOf(deletedProductId));
            }
        }
        InstuLearnAPI_Methods.pathParam(pathParam);
    }


    @When("api kullanicisi GET request gonderir ve donen response'i kaydeder.")
    public void api_kullanicisi_get_request_gonderir_ve_donen_response_i_kaydeder() {
        InstuLearnAPI_Methods.sendRequest("GET", null);
    }

    @When("api kullanicisi {string} request gonderir ve donen response'i kaydedr.")
    public void api_kullanicisi_request_gonderir(String method) {

        String upper = method.toUpperCase();
        if (upper.equals("GET") || upper.equals("DELETE")) {
            InstuLearnAPI_Methods.sendRequest(upper, null);
        }
        else {
            Object body = jsonObjectBody.isEmpty() ? "{}" : jsonObjectBody.toString();
            InstuLearnAPI_Methods.sendRequest(upper, body);
        }
    }


    @Then("api kullanicisi status code'un {int} oldugunu dogrular.")
    public void api_kullanicisi_status_code_un_oldugunu_dogrular(Integer code) {
        InstuLearnAPI_Methods.statusCodeAssert(code);
    }

    @Then("api kullanicisi response body'deki {string} bilgisinin {string} oldugunu dogrular.")
    public void api_kullanicisi_response_body_deki_bilgisinin_oldugunu_dogrular(String key, String value) {
        InstuLearnAPI_Methods.assertBody(key, value);
    }

    @And("api kullanicisi response body icindeki {int} indexe sahip olanin {int}, {string}, {string}, {int}, {int}, {string}, {int}, {int}, {string}, {int}, {int}, {string}, {string}, {string}, {string}, {string} bilgileri icerdigini dogrular.")
    public void example_ile_get_sorgulama(Integer dataIntex,
                                          Integer creator_id,
                                          String type,
                                          String slug,
                                          Integer category_id,
                                          Integer price,
                                          String point,
                                          Integer unlimited_inventory,
                                          Integer ordering,
                                          String inventory,
                                          Integer id,
                                          Integer product_id,
                                          String locale,
                                          String title,
                                          String seo_description,
                                          String summary,
                                          String description) {

        JsonPath jsonPath = InstuLearnAPI_Methods.response.jsonPath();
        String base = "data.products[" + dataIntex + "]";

        assertEquals(creator_id, jsonPath.getInt(base + ".creator_id"));
        assertEquals(type, jsonPath.getString(base + ".type"));
        assertEquals(slug, jsonPath.getString(base + ".slug"));
        assertEquals(category_id, jsonPath.getInt(base + ".category_id"));
        assertEquals(price, jsonPath.getInt(base + ".price"));
        assertEquals(unlimited_inventory, jsonPath.getInt(base + ".unlimited_inventory"));
        assertEquals(ordering, jsonPath.getInt(base + ".ordering"));


        assertEquals(
                inventory.equals("null") ? null : inventory,
                jsonPath.get(base + ".inventory")
        );

        assertEquals(
                point.equals("null") ? null : point,
                jsonPath.get(base + ".point")
        );


        String tBase = base + ".translations[0]";
        assertEquals(id, jsonPath.getInt(tBase + ".id"));
        assertEquals(product_id, jsonPath.getInt(tBase + ".product_id"));
        assertEquals(locale, jsonPath.getString(tBase + ".locale"));
        assertEquals(title, jsonPath.getString(tBase + ".title"));
        assertTrue(jsonPath.getString(tBase + ".seo_description").contains(seo_description));
        assertTrue(jsonPath.getString(tBase + ".summary").contains(summary));
        assertTrue(jsonPath.getString(tBase + ".description").contains(description));



    }



    @Then("api kullanicisi response body icindeki {int} indexteki product'in gerekli alanlara sahip oldugunu dogrular.")
    public void exits_get_sorgulama(int index) {

        JsonPath jsonPath = InstuLearnAPI_Methods.response.jsonPath();
        String base = "data.products[" + index + "]";
        String responseString = InstuLearnAPI_Methods.response.asString();

        assertNotNull(jsonPath.get(base + ".id"));
        assertNotNull(jsonPath.get(base + ".creator_id"));
        assertNotNull(jsonPath.get(base + ".type"));
        assertNotNull(jsonPath.get(base + ".slug"));
        assertNotNull(jsonPath.get(base + ".category_id"));
        assertNotNull(jsonPath.get(base + ".price"));
        assertNotNull(jsonPath.get(base + ".unlimited_inventory"));
        assertNotNull(jsonPath.get(base + ".ordering"));

        assertTrue(responseString.contains("\"point\""));
        assertTrue(responseString.contains("\"inventory\""));
        assertTrue(responseString.contains("\"title\""));
        assertTrue(responseString.contains("\"seo_description\""));
        assertTrue(responseString.contains("\"summary\""));
        assertTrue(responseString.contains("\"description\""));


        String tBase = base + ".translations[0]";
        assertNotNull(jsonPath.get(tBase + ".id"));
        assertNotNull(jsonPath.get(tBase + ".product_id"));
        assertNotNull(jsonPath.get(tBase + ".locale"));
        assertNotNull(jsonPath.get(tBase + ".title"));
        assertTrue(responseString.contains("\"translations\""));

    }


    // ******************************************** US022 ********************************************************************************************************************************************************************

    @Then("api kullanicisi product detaylarinin {int}, {int}, {string}, {string}, {int}, {int}, {string}, {int}, {int}, {string}, {int}, {int}, {string}, {string}, {string}, {string}, {string} oldugunu dogrular.")
    public void api_kullanicisi_product_detaylarinin_oldugunu_dogrular(int id,
                                                                       int creator_id,
                                                                       String type,
                                                                       String slug,
                                                                       int category_id,
                                                                       int price,
                                                                       String point,
                                                                       int unlimited_inventory,
                                                                       int ordering,
                                                                       String inventory,
                                                                       int translation_id,
                                                                       int product_id,
                                                                       String locale,
                                                                       String title,
                                                                       String seo_description,
                                                                       String summary,
                                                                       String description){


        jsonPath = InstuLearnAPI_Methods.response.jsonPath();
        String base = "data";

        assertEquals(id, jsonPath.getInt(base + ".id"));
        assertEquals(creator_id, jsonPath.getInt(base + ".creator_id"));
        assertEquals(type, jsonPath.getString(base + ".type"));
        assertEquals(slug, jsonPath.getString(base + ".slug"));
        assertEquals(category_id, jsonPath.getInt(base + ".category_id"));
        assertEquals(price, jsonPath.getInt(base + ".price"));
        assertEquals(unlimited_inventory, jsonPath.getInt(base + ".unlimited_inventory"));
        assertEquals(ordering, jsonPath.getInt(base + ".ordering"));

        String actualInventory = jsonPath.getString(base + ".inventory");
        if (actualInventory == null) actualInventory = "null";
        assertEquals(inventory, actualInventory);

        String actualPoint = jsonPath.getString(base + ".point");
        if (actualPoint == null) actualPoint = "null";
        assertEquals(point, actualPoint);

        String tbase = "data.translations[0]";
        assertEquals(translation_id, jsonPath.getInt(tbase + ".id"));
        assertEquals(product_id, jsonPath.getInt(tbase + ".product_id"));

        assertEquals(locale, jsonPath.getString(tbase + ".locale"));
        assertEquals(title, jsonPath.getString(tbase + ".title"));
        assertEquals(seo_description, jsonPath.getString(tbase + ".seo_description"));
        assertEquals(summary, jsonPath.getString(tbase + ".summary"));
        assertTrue(jsonPath.getString(tbase + ".description").contains(description));

    }

    // ******************************************** US023 ********************************************************************************************************************************************************************

    @Given("api kullanicisi addProduct icin gecerli POST body hazirlar.")
    public void api_kullanicisi_add_product_icin_gecerli_post_body_hazirlar() {
        jsonObjectBody.put("type", "virtual");
        jsonObjectBody.put("price", 100);
        jsonObjectBody.put("category_id", 2);
        jsonObjectBody.put("title", "Test Product Title");
        jsonObjectBody.put("summary", "Short summary for test product");
        jsonObjectBody.put("description", "This is a test product description");
        System.out.println(jsonObjectBody);
    }

    @Given("api kullanicisi bos bir body hazirlar.")
    public void api_kullanicisi_bos_body_hazirlar() {
        jsonObjectBody = new JSONObject();
    }

    @When("api kullanicisi POST request gonderir ve donen response'i kaydeder.")
    public void api_kullanicisi_post_request_gonderir_ve_donen_response_i_kaydeder() {

        InstuLearnAPI_Methods.sendRequest("POST", jsonObjectBody.toString());

    }

    @And("api kullanicisi addProduct icin bos POST body hazirlar.")
    public void api_kullanicisi_addProduct_icin_bos_POST_body_hazirlar() {
        jsonObjectBody = new JSONObject();
    }



    @And("api kullanicisi response bodydeki {string} bilgisini kaydeder.")
    public void api_kullanicisi_response_bodydeki_kaydeder(String fieldName) {

        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        String raw = jp.getString("\"" + fieldName + "\"");
        int idValue = Integer.parseInt(raw);
        if (fieldName.contains("Added"))      addedProductId = idValue;
        else if (fieldName.contains("Updated")) updatedProductID = idValue;
        else if (fieldName.contains("Deleted")) deletedProductId = idValue;
    }


    @And("api kullanicisi product bilgilerinin olusturulan kayit ile uyumlu oldugunu dogrular.")
    public void apiKullanicisiProductBilgilerininOlusturulanKayitIleUyumluOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();   // GET response’u
        String tbase = "data.translations[0]";

        assertEquals("virtual", jp.getString("data.type"));
        assertEquals(100, jp.getInt("data.price"));
        assertEquals(2, jp.getInt("data.category_id"));

        assertEquals("Test Product Title", jp.getString(tbase + ".title"));
        assertTrue(jp.getString(tbase + ".summary").contains("Short summary"));
        assertTrue(jp.getString(tbase + ".description").contains("test"));
    }

    // ******************************************** US024 ********************************************************************************************************************************************************************
    @Given("api kullanicisi updateProduct icin gecerli PATCH body hazirlar.")
    public void api_kullanicisi_update_product_icin_gecerli_patch_body_hazirlar() {
        jsonObjectBody = new JSONObject();
        jsonObjectBody.put("type", "virtual");
        jsonObjectBody.put("price", 150);
        jsonObjectBody.put("category_id", 2);
        jsonObjectBody.put("title", "Introduction to Yoga: A Beginner's Guide Video Course");
        jsonObjectBody.put("summary", "Discover the transformative power of yoga and embark on a journey to wellness.");
        jsonObjectBody.put("description",
                "Are you ready to embark on a journey to holistic wellness? 'Introduction to Yoga: A Beginner's Guide' is designed for individuals who want to explore the ancient practice of yoga and reap its numerous benefits. In this comprehensive course, you will learn the fundamentals of yoga, including basic poses, breathing techniques, and meditation practices. Led by experienced yoga instructors, you will develop strength, flexibility, and inner peace as you progress through the course. Whether you're a complete beginner or looking to deepen your practice, this course will empower you to cultivate a healthier mind, body, and spirit. Join us and unlock the transformative power of yoga today!"
        );
        System.out.println("PATCH Body = " + jsonObjectBody);
    }

    @And("api kullanicisi response body'deki Updated Product ID bilgisinin path parametresi ile ayni oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiUpdatedProductIDBilgisininPathParametresiIleAyniOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        String rawId = jp.getString("\"Updated Product ID\"");
        int updatedId = Integer.parseInt(rawId);
        Assert.assertEquals(InstuLearnAPI_Methods.id, updatedId);
    }


    @And("api kullanicisi product bilgilerinin guncellenen kayit ile uyumlu oldugunu dogrular.")
    public void apiKullanicisiProductBilgilerininGuncellenenKayitIleUyumluOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        Assert.assertEquals(updatedProductID, jp.getInt("data.id"));
        Assert.assertEquals("virtual", jp.getString("data.type"));
        Assert.assertEquals(150, jp.getInt("data.price"));
        Assert.assertEquals(2, jp.getInt("data.category_id"));

        String tBase = "data.translations[0]";
        Assert.assertEquals("Introduction to Yoga: A Beginner's Guide Video Course", jp.getString(tBase + ".title"));
        Assert.assertTrue(jp.getString(tBase + ".summary").contains("Discover the transformative power of yoga"));
        Assert.assertTrue(jp.getString(tBase + ".description").startsWith("Are you ready to embark on a journey to holistic wellness?"));
    }

    // ******************************************** US025 ********************************************************************************************************************************************************************
    @And("api kullanicisi response body'deki Deleted Product Id bilgisinin path parametresi ile ayni oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiDeletedProductIdBilgisininPathParametresiIleAyniOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        String raw = jp.getString("\"Deleted Product Id\"");
        deletedProductId = Integer.parseInt(raw);
        Assert.assertEquals( InstuLearnAPI_Methods.id, deletedProductId);
    }


}
