package stepdefinitions;

import com.google.gson.Gson;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.restassured.path.json.JsonPath;
import org.json.JSONObject;
import org.junit.Assert;
import utilities.InstuLearnAPI_Utilities.InstuLearnAPI_Methods;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CoursePricePlans {
    int DeletedPricePlan;
    int UpdatedPricePlansID;
    JSONObject jsonObjectBody = new JSONObject();
    static int pricePlan;
    private HashMap<String, Object> requestBody;

    @Then("api kullanicisi addPricePlan icin post body hazirlar")
    public void apiKullanicisiAddPricePlanIcinRequestBodyHazirlar() {


        requestBody = new HashMap<>();
        requestBody.put("title", "slm Price Plans");
        requestBody.put("dateRange", "2025-11-25 - 2026-06-30");
        requestBody.put("discount", 20);
        requestBody.put("capacity", 50);
        requestBody.put("webinar_id", 2002);
        System.out.println("Request Body: " + new Gson().toJson(requestBody));


    }


    @And("api kullanicisi response bodydeki  pricePlan ID'yi kaydeder.")
    public void apiKullanicisiResponseBodydekiAddedPricePlanIDYiKaydeder() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        String rawId = jp.getString("\"Added Product ID\"");

        pricePlan = Integer.parseInt(rawId);
        System.out.println("kaydedilen Added Product ID  " + pricePlan);

    }

    @And("api kullanicisi pricePlan bilgilerinin olusturulan kayit ile uyumlu oldugunu dogrular.")
    public void apiKullanicisiPricePlanBilgilerininOlusturulanKayitIleUyumluOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();   // GET response’u
        String tbase = "data.translations[0]";

        assertEquals("slm Price Plans", jp.getString("data.title"));
        assertEquals(20, jp.getInt("data.discount"));
        assertEquals(50, jp.getInt("data.capacity"));
        assertEquals(2002, jp.getInt("data.webinar_id"));


    }

    @And("api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.")
    public void apiKullanicisiUpdatePricePlanIcinGecerliPATCHBodyHazirlar() {
        jsonObjectBody = new JSONObject();
        jsonObjectBody.put("title", "slm Price Plans");
        jsonObjectBody.put("discount", 20);
        jsonObjectBody.put("capacity", 50);
        jsonObjectBody.put("webinar_id", 2002);

        System.out.println("PATCH Body = " + jsonObjectBody);
    }

    @And("api kullanicisi response body'deki Updated Price Plans ID bilgisinin path parametresi ile ayni oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiUpdatedPricePlansIDBilgisininPathParametresiIleAyniOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        String rawId = jp.getString("\"Updated Price Plans ID\"");
        int updatedId = Integer.parseInt(rawId);
        Assert.assertEquals(InstuLearnAPI_Methods.id, updatedId);
    }

    @And("api kullanicisi PricePlan bilgilerinin guncellenen kayit ile uyumlu oldugunu dogrular.")
    public void apiKullanicisiPricePlanBilgilerininGuncellenenKayitIleUyumluOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        Assert.assertEquals(UpdatedPricePlansID, jp.getInt("data.id"));
        Assert.assertEquals(15, jp.getInt("data.discount"));
        Assert.assertEquals(43, jp.getInt("data.capacity"));
        Assert.assertEquals(2002, jp.getInt("data.webinar_id"));

        String tBase = "data.translations[0]";
        Assert.assertEquals("Test Price Plans", jp.getString(tBase + ".title"));
//yorum
    }

    @And("api kullanicisi response body'deki Deleted Price Plan Id bilgisinin path parametresi ile ayni oldugunu dogrular.")
    public void apiKullanicisiResponseBodyDekiDeletedPricePlanIdBilgisininPathParametresiIleAyniOldugunuDogrular() {
        JsonPath jp = InstuLearnAPI_Methods.response.jsonPath();
        String raw = jp.getString("\"Deleted Price Plan Id\"");
        DeletedPricePlan = Integer.parseInt(raw);
        Assert.assertEquals( InstuLearnAPI_Methods.id, DeletedPricePlan);
    }
}
