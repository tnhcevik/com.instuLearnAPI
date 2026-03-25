package stepdefinitions;

import io.cucumber.java.en.*;
import utilities.DB_utilities.DB_Utils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class DB_become_instructor_Stepdefinitions {



    private Map<String, Integer> actualCounts = new HashMap<>();



    @When("kullanici rollere göre kisi sayılarını sorgular")
    public void kullanici_rollere_göre_kisi_sayılarını_sorgular() throws SQLException {


        String query = "SELECT role, COUNT(id) AS count FROM become_instructors GROUP BY role";
        try (Statement st = DB_Utils.connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {
        while (rs.next()) {
            String role = rs.getString("role");
            int count = rs.getInt("count");
            actualCounts.put(role, count);
        }}
    }
    @Then("role {string} sahip kisi sayısının {int} oldugu dogrulanır")
    public void role_sahip_kisi_sayısının_oldugu_dogrulanır(String expectedRole, Integer expectedCount) {
        String errorMessage = "HATA: Veritabanından gelen sonuçlarda '" + expectedRole + "' rolü bulunamadı!";
        assertTrue(errorMessage, actualCounts.containsKey(expectedRole));

        Integer actualCount = actualCounts.get(expectedRole);
        assertEquals("Doğrulama Başarısız: '" + expectedRole +
                        "' rolü için beklenen sayı " + expectedCount +
                        " ama gerçek sayı " + actualCount + ".",
                expectedCount, actualCount);
    }


}
