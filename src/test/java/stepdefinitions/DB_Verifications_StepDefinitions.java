package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class DB_Verifications_StepDefinitions {

    int userId;
    PreparedStatement ps;
    int insertedId;
    ResultSet rs;

    @When("verifications tablosuna yeni bir kayıt eklenir")
    public void verifications_tablosuna_yeni_bir_kayıt_eklenir() throws SQLException {
        userId = DB_users_zoom_api_Stepdefinitions.userId;

        String query = "INSERT INTO verifications (user_id, mobile, email, code, created_at) " +
                "VALUES (?, ?, ?, ? ,?) ";

        ps = DB_Utils.connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, userId);
        ps.setString(2, "1234534");
        ps.setString(3, "ogrenci@gmail.com");
        ps.setString(4, "87931");
        int createdValue = (int) (System.currentTimeMillis() / 1000);
        ps.setInt(5, createdValue);


        ps.executeUpdate();
        rs = ps.getGeneratedKeys();

        if (rs.next()) {
            insertedId = rs.getInt(1);
            System.out.println("Eklenen kaydın ID'si = " + insertedId);
        } else {
            throw new RuntimeException("MySQL AUTO_INCREMENT ID alınamadı!");
        }


    }

    @Then("verinin basariyla eklendigi dogrulanir")
    public void verinin_basariyla_eklendigi_dogrulanir() throws SQLException {

        String selectQuery = "SELECT user_id, email, code FROM verifications WHERE id = ?";
        ps = DB_Utils.connection.prepareStatement(selectQuery);
        ps.setInt(1, insertedId);
        rs = ps.executeQuery();


        // Assertions

        if (rs.next()) {
            // a. Çekilen veriyi alın
            int actualUserId = rs.getInt("user_id");
            String actualEmail = rs.getString("email");
            String actualCode = rs.getString("code");

            // b. Beklenen değerlerle karşılaştırın (Assert)

            // user_id kontrolü:
            assertEquals("User ID dogrulanamadi", userId, actualUserId);

            // email kontrolü:
            assertEquals("Email dogrulanamadi", "ogrenci@gmail.com", actualEmail);

            // code kontrolü:
            assertEquals("Code dogrulanamadi", "87931", actualCode);

            System.out.println(" Kayıt veritabanından başarıyla çekildi ve doğrulandı.");

        } else {

            throw new RuntimeException("Hata! Eklenen kayıt veritabanında bulunamadı (ID: " + insertedId + ")");
        }


    }

    @Then("basariyla eklenen verinin tablodan silinebildigi dogrulanir")
    public void basariyla_eklenen_verinin_tablodan_silinebildigi_dogrulanir() throws SQLException {
        String deleteQuery = "DELETE FROM verifications WHERE id = ?";
        try (PreparedStatement psDelete = DB_Utils.connection.prepareStatement(deleteQuery)) {
            psDelete.setInt(1, insertedId);

            int affectedRows = psDelete.executeUpdate();

            // 1. Doğrulama: Silme işleminin 1 satırı etkilediğini kontrol et.
            assertEquals("Silme işlemi 1 satırı etkilemedi!", 1, affectedRows);

            System.out.println(" Kayıt silme işlemi başarılı.");
        }


        // SELECT Sorgusu (Silindiğini teyit etmek için)
        String selectQuery = "SELECT id FROM verifications WHERE id = ?";

        try (PreparedStatement psSelect = DB_Utils.connection.prepareStatement(selectQuery)) {
            psSelect.setInt(1, insertedId);
            rs = psSelect.executeQuery();

            // Veritabanında kayıt kalmamalı (rs.next() false dönmeli)
            assertFalse("Hata! Silinen kayıt hala veritabanında bulunuyor.", rs.next());

            System.out.println(" Silinen kaydın veritabanında bulunmadığı doğrulandı. Test tamamlandı.");
        }

    }
}
