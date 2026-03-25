package stepdefinitions;

import config_Requirements.InstuLearnConfigLoader;
import io.cucumber.java.en.*;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.sql.*;

public class DB_users_zoom_api_Stepdefinitions {
    InstuLearnConfigLoader instuLearnConfigLoader = new InstuLearnConfigLoader();
    String dbUrl;
    String username;
    String password;
    PreparedStatement ps;
    public static int userId;
    int insertedId;
    ResultSet rs;


    @Given("Database baglantisi olusturulur")
    public void databaseBaglantisiOlusturulur() {

        dbUrl = instuLearnConfigLoader.getDatabaseConfig("URL");
        username = instuLearnConfigLoader.getDatabaseConfig("USERNAME");
        password = instuLearnConfigLoader.getDatabaseConfig("PASSWORD");

        DB_Utils.createConnection(dbUrl, username, password);


    }

    @And("users tablosundan geçerli bir user_id alınır")
    public void usersTablosundanGeçerliBirUser_idAlınır() throws SQLException {
        userId = DB_Utils.getValidUserIdFromUsersTable();

    }

    @When("users_zoom_api tablosuna yeni bir kayıt eklenir")
    public void users_zoom_api_tablosuna_yeni_bir_kayıt_eklenir() throws SQLException {
        String query = "INSERT INTO users_zoom_api (user_id, jwt_token, api_key, api_secret,created_at) " +
                "VALUES (?, ?, ?, ? ,?) ";

        ps = DB_Utils.connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, userId);
        ps.setString(2, "testjwt123");
        ps.setString(3, "apikey");
        ps.setString(4, "apisecret");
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

    @When("eklenen kaydın account_id değeri {string} olarak güncellenir")
    public void eklenen_kaydın_account_id_değeri_olarak_güncellenir(String newAccountId) throws SQLException {
        String sql = "UPDATE users_zoom_api SET account_id = ? WHERE id = ?";
        ps = DB_Utils.connection.prepareStatement(sql);
        ps.setString(1, newAccountId);
        ps.setInt(2, insertedId);

        ps.executeUpdate();
    }

    @Then("kaydın account_id değerinin {string} olduğu doğrulanır")
    public void kaydın_account_id_değerinin_olduğu_doğrulanır(String expectedValue) throws SQLException {

        String sql = "SELECT account_id FROM users_zoom_api WHERE id = ?";
        ps = DB_Utils.connection.prepareStatement(sql);
        ps.setInt(1, insertedId);

        rs = ps.executeQuery();

        if (rs.next()) {
            String actual = rs.getString("account_id");
            Assert.assertEquals(expectedValue, actual);
            System.out.println("Doğrulama başarılı → account_id = " + actual);
        } else {
            Assert.fail("Kayıt bulunamadı!");
        }


    }

    @Then("Database bağlantısı kapatılır")
    public void database_bağlantısı_kapatılır() {
        DB_Utils.closeConnection();

    }


}
