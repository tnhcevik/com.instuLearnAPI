
package stepdefinitions;

import InstuLearnhooks.InstuLearnHooksAPI;
import io.cucumber.java.en.*;
import io.restassured.path.json.JsonPath;
import org.json.JSONObject;
import org.junit.Assert;
import utilities.InstuLearnAPI_Utilities.InstuLearnAPI_Methods;
import utilities.InstuLearnAPI_Utilities.InstuLearnTestData;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ProductCategory_StepDefinitions {


    JSONObject requestBody;
    int addedProductCategoryId;
    int updatedProductCategoryId;
    int deletedProductCategoryId;




    @Given("api kullanicisi {string} token ile Base url olusturur.")
    public void api_kullanicisi_token_ile_base_url_olusturur(String userType) {

        InstuLearnHooksAPI.setUpApi(userType);

    }

    @Given("api kullanicisi {string} Path parametrelerini olusturur.")
    public void api_kullanicisi_path_parametrelerini_olusturur(String pathParam) {

        if (pathParam.contains("{id}")) {

            if (updatedProductCategoryId != 0) {
                pathParam = pathParam.replace("{id}", String.valueOf(updatedProductCategoryId));
            } else if (addedProductCategoryId != 0) {
                pathParam = pathParam.replace("{id}", String.valueOf(addedProductCategoryId));
            } else if (deletedProductCategoryId != 0){
                pathParam = pathParam.replace("{id}", String.valueOf(deletedProductCategoryId));
            }
        }
        InstuLearnAPI_Methods.pathParam(pathParam);

    }

    @When("api kullanicisi {string} request gönderir ve dönen Response'i kaydeder.")
    public void apiKullanicisiRequestGönderirVeDönenResponseIKaydeder(String httpMethod) {
        String upper = httpMethod.toUpperCase();
        if (upper.equals("GET") || upper.equals("DELETE")) {
            InstuLearnAPI_Methods.sendRequest(upper, null);
        }
        else {

            InstuLearnAPI_Methods.sendRequest(upper, requestBody.toString());
        }
    }

    @Then("api kullanicisi Status code'un {int} oldugunu dogrular.")
    public void api_kullanicisi_status_code_un_oldugunu_dogrular(Integer statusCode) {
        InstuLearnAPI_Methods.statusCodeAssert(statusCode);

    }

    @Then("api kullanicisi Response body'deki {string} bilgisinin {string} oldugunu dogrular.")
    public void api_kullanicisi_response_body_deki_bilgisinin_oldugunu_dogrular(String key, String value) {
        InstuLearnAPI_Methods.assertBody(key, value);
    }







    @Then("api kullanicisi response body de {int}. indexe sahip olanin parent_id,order,title,id,product_category_id,locale bilgileri icerdigi dogrular.")
    public void apiKullanicisiResponseBodyDeIndexeSahipOlaninParent_idOrderTitleIdProduct_category_idLocaleBilgileriIcerdigiDogrular(int index) {

        // 1. indexteki kategori objesini alıyoruz
        Map<String, Object> category = InstuLearnAPI_Methods.response.jsonPath()
                .getMap("data.categories[" + index + "]");

        // 2. translations listesindeki ilk objeyi alıyoruz
        List<Map<String, Object>> translations = (List<Map<String, Object>>) category.get("translations");
        Map<String, Object> translation = translations != null && !translations.isEmpty() ? translations.get(0) : null;

        // 3. Alanların body'de varlığını doğruluyoruz
        assertTrue(category.containsKey("parent_id"), "parent_id alani yok");
        assertTrue(category.containsKey("icon"), "icon alani yok");
        assertTrue(category.containsKey("order"), "order alani yok");
        assertTrue(category.containsKey("title"), "title alani yok");

        assertNotNull(translation, "translations listesi bos");
        if (translation != null) {
            assertTrue(translation.containsKey("id"), "id alani yok");
            assertTrue(translation.containsKey("title"), "title alani yok");
            assertTrue(translation.containsKey("product_category_id"), "product_category_id alani yok");
            assertTrue(translation.containsKey("locale"), "locale alani yok");
        }

    }



    @Then("dönen response body icindeki list datalarinin icerikleri dogrulanir")
    public void dönen_response_body_icindeki_list_datalarinin_icerikleri_dogrulanir() {

        //  expected data olustur

        Map<String, Object> expMapBody = InstuLearnTestData.expectedResponseMapforProductCategory();

        Map<String,Object> responseMap= InstuLearnAPI_Methods.response.as(HashMap.class);

        Assert.assertEquals(expMapBody.get("remark"),responseMap.get("remark"));
        Assert.assertEquals(expMapBody.get("status"),responseMap.get("status"));
        Assert.assertEquals(((Map)expMapBody.get("data")).get("id"),((Map)responseMap.get("status")).get("id"));
        Assert.assertEquals(((Map)expMapBody.get("data")).get("id"),((Map)responseMap.get("status")).get("id"));
        Assert.assertEquals(((Map)expMapBody.get("data")).get("parent_id"),((Map)responseMap.get("status")).get("parent_id"));
        Assert.assertEquals(((Map)expMapBody.get("data")).get("icon"),((Map)responseMap.get("status")).get("icon"));
        Assert.assertEquals(((Map)expMapBody.get("data")).get("order"),((Map)responseMap.get("status")).get("order"));
        Assert.assertEquals(((Map)((Map)expMapBody.get("data")).get("translations")).get("id"),((Map)((Map)responseMap.get("status")).get("title")).get("id"));
        Assert.assertEquals(((Map)((Map)expMapBody.get("data")).get("translations")).get("product_category_id"),((Map)((Map)responseMap.get("status")).get("translations")).get("product_category_id"));
        Assert.assertEquals(((Map)((Map)expMapBody.get("data")).get("translations")).get("locale"),((Map)((Map)responseMap.get("status")).get("translations")).get("locale"));
        Assert.assertEquals(((Map)((Map)expMapBody.get("data")).get("translations")).get("title"),((Map)((Map)responseMap.get("status")).get("translations")).get("title"));






    }

    @Given("api kullanicisi addProductCategory icin gecerli POST body hazirlar.")
    public void api_kullanicisi_add_product_category_icin_gecerli_post_body_hazirlar() {

      requestBody=new JSONObject();
       requestBody.put("title","Educational Equipment");

    }

    @Given("api kullanicisi addProductCategory icin data icermeyen body hazirlar.")
    public void api_kullanicisi_add_product_category_icin_data_icermeyen_body_hazirlar() {
        requestBody = new JSONObject();
    }




    @And("kullanici Patch request icin body olusturur")
    public void kullaniciPatchRequestIcinBodyOlusturur() {
        requestBody=new JSONObject();
        requestBody.put("title","Education");
    }

    @And("api kullanicisi response body'deki Updated ProductCategory ID bilgisinin path parametresi ile ayni oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiUpdatedProductCategoryIDBilgisininPathParametresiIleAyniOldugunuDogrular() {

       JsonPath jsonPath= InstuLearnAPI_Methods.response.jsonPath();
       int updatedCategoryId=jsonPath.get("Updated Category Id");

       Assert.assertEquals(InstuLearnAPI_Methods.id,updatedCategoryId);
        System.out.println("---------------");
        System.out.println(updatedCategoryId);

    }




    @And("kullanici Response body deki {string} kaydeder")
    public void kullaniciResponseBodyDekiKaydeder(String fieldName) {
        JsonPath resJP = InstuLearnAPI_Methods.response.jsonPath();

        String raw = resJP.getString("\"" + fieldName + "\"");
        int idValue = Integer.parseInt(raw);
        if (fieldName.contains("Added"))      addedProductCategoryId = idValue;
        else if (fieldName.contains("Updated")) updatedProductCategoryId = idValue;
        else if (fieldName.contains("Deleted")) deletedProductCategoryId = idValue;
    }

    @Then("api kullanicisi response body'deki Deleted Product Category Id bilgisinin path parametresi ile ayni oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiDeletedProductCategoryIdBilgisininPathParametresiIleAyniOldugunuDogrular() {

        Assert.assertEquals(deletedProductCategoryId, InstuLearnAPI_Methods.id);
    }
}

