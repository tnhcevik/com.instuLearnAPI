package stepdefinitions;

<<<<<<< HEAD
import config_Requirements.ConfigLoader;
import io.cucumber.java.PendingException;
=======
import config_Requirements.InstuLearnConfigLoader;
>>>>>>> 3f489985e1b04ebc9f32f01015767f950ca134ef
import io.cucumber.java.en.*;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB_Webinars_Stepdefinitions {

    InstuLearnConfigLoader config = new InstuLearnConfigLoader();
    String query;
    Object actualId;
    List<List<Object>> userList;

    @Given("database baglantisi kurulur")
    public void database_baglantisi_kurulur() {
        String url = config.getConfigValue("database", "URL");
        String username = config.getConfigValue("database", "USERNAME");
        String password = config.getConfigValue("database", "PASSWORD");
        DB_Utils.createConnection(url, username, password);
    }

    public String buildSelectQuery(String table, String columns, String condition) {
        String query = "SELECT " + columns + " FROM " + table;
        if (condition != null && !condition.trim().isEmpty()) {
            query += " WHERE " + condition;
        }
        return query;
    }

    @When("webinars tablosunda start_date {string} olan kaydin id bilgisi sorgulanir")
    public void webinars_tablosunda_start_date_olan_kaydin_id_bilgisi_sorgulanir(String startDate) {
        query = buildSelectQuery(
                "webinars",
                "id",
                "start_date = " + startDate);
        actualId = DB_Utils.getCellValue(query);
    }

    @Then("donen id degeri {string} olmali")
    public void donen_id_degeri_olmali(String expectedId) {
        Assert.assertEquals(expectedId, actualId.toString());
    }

    @Then("database baglantisi kapatilir")
    public void database_baglantisi_kapatilir() {
        DB_Utils.closeConnection();
    }

    // ******************************************** US008 users ************************************

    @When("users tablosunda finansal ve taksit onayi yapilmis kullanicilar sorgulanir")
    public void users_tablosunda_finansal_ve_taksit_onayi_yapilmis_kullanicilar_sorgulanir() {
        query = buildSelectQuery(
                "users",
                "*",
                "financial_approval = 1 AND installment_approval = 1");
        userList = DB_Utils.getQueryResultList(query);
    }

    @Then("donen kullanici listesi bos olmamali")
    public void donen_kullanici_listesi_bos_olmamali() {
        Assert.assertFalse(userList.isEmpty());
    }


}

