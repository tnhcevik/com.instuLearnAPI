package stepdefinitions;
<<<<<<< HEAD
import config_Requirements.ConfigLoader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import io.cucumber.java.en.*;
import io.cucumber.java.en.*;
=======


import config_Requirements.InstuLearnConfigLoader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
>>>>>>> 3f489985e1b04ebc9f32f01015767f950ca134ef
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.sql.SQLException;
import java.util.List;
public class DB_Stepdefinitions {
<<<<<<< HEAD

    ConfigLoader configLoader = new ConfigLoader();
    String dbUrl;
    String username;
    String password;
    Object toplamToplantiSuresi;
    List<List<Object>> sorguSonuclari;
=======
        InstuLearnConfigLoader instuLearnConfigLoader = new InstuLearnConfigLoader();
        String dbUrl;
        String username;
        String password;
        Object totalMeetingTime;
        List<List<Object>> queryResults;

        // Background: Database connection established
        @Given("Database connection established")
        public void database_connection_established() {
            dbUrl = instuLearnConfigLoader.getDatabaseConfig("URL");
            username = instuLearnConfigLoader.getDatabaseConfig("USERNAME");
            password = instuLearnConfigLoader.getDatabaseConfig("PASSWORD");
>>>>>>> 3f489985e1b04ebc9f32f01015767f950ca134ef

    // Background: Veritabanı bağlantısı kuruldu
    @Given("Veritabanı bağlantısı kuruldu")
    public void veritabani_baglantisi_kuruldu() {

        // Config dosyasından veritabanı bilgilerini al
        dbUrl = configLoader.getDatabaseConfig("URL");
        username = configLoader.getDatabaseConfig("USERNAME");
        password = configLoader.getDatabaseConfig("PASSWORD");

        // Veritabanına bağlan
        DB_Utils.createConnection(dbUrl, username, password);
        System.out.println(" Veritabanı bağlantısı başarıyla kuruldu.");

        try {
            // Bağlantı aktif mi kontrol et
            boolean gecerliMi = DB_Utils.connection.isValid(5);
            System.out.println(" Veritabanı bağlantı durumu: " + gecerliMi);
        } catch (SQLException e) {
            throw new RuntimeException(" Veritabanı bağlantısı doğrulanamadı: " + e.getMessage());
        }
    }

    // US01: Kullanıcının toplam toplantı süresini hesapla
    @When("Kullanıcı için {string} sütunundaki veriyi {string} tablosunda toplam toplantı süresi \\(dakika) olarak hesapla")
    public void kullanıcıIçinSütunundakiVeriyiTablosundaToplamToplantıSüresiDakikaOlarakHesapla(String arg0, String arg1) {

        String sorgu = "SELECT SUM(" +
                "TIME_TO_SEC(STR_TO_DATE(SUBSTRING_INDEX(mt.time, '-', -1), '%h:%i%p')) - " +
                "TIME_TO_SEC(STR_TO_DATE(SUBSTRING_INDEX(mt.time, '-', 1), '%h:%i%p'))" +
                ") / 60 AS total_time " +
                "FROM users u " +
                "JOIN meetings m ON m.creator_id = u.id " +
                "JOIN meeting_times mt ON mt.meeting_id = m.id " +
                "WHERE u.email = 'oske.work@gmail.com' " +
                "AND mt.time REGEXP '^[0-9]{1,2}:[0-9]{2}(AM|PM)-[0-9]{1,2}:[0-9]{2}(AM|PM)$'";

        toplamToplantiSuresi = DB_Utils.getCellValue(sorgu);
    }

    @Then("Bilgilerin başarıyla alındığını doğrula")
    public void bilgilerin_basarili_sekilde_alindigini_dogrula() {
        Assert.assertNotNull(" Toplam toplantı süresi bulunamadı!", toplamToplantiSuresi);
    }


    @Then("Veritabanı bağlantısını kapat")
    public void veritabani_baglantisini_kapat() {
        DB_Utils.closeConnection();
        System.out.println(" Veritabanı bağlantısı kapatıldı.");
    }



    // US02: Toplantıları durumlarına göre listele
    @Given("Rezerve edilen toplantılar tablosunda durumlara göre gruplama yapan sorgu hazırlanır")
    public void durumlara_gore_gruplama_sorgusu_hazirlanir() {

        String sorgu = "SELECT status, COUNT(*) AS total_meetings, " +
                "(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM reserve_meetings)) AS percentage " +
                "FROM reserve_meetings " +
                "GROUP BY status;";

        sorguSonuclari = DB_Utils.getQueryResultList(sorgu);

        System.out.println(" Sorgu Sonuçları:");
        sorguSonuclari.forEach(System.out::println);
    }

    @Then("Durum {string} olmalıdır")
    public void durum_olmali(String beklenenDurum) {

        boolean durumBulundu = sorguSonuclari.stream()
                .anyMatch(satir -> satir.get(0).toString().equalsIgnoreCase(beklenenDurum));

        Assert.assertTrue(" Durum bulunamadı: " + beklenenDurum, durumBulundu);
    }

    @Then("Toplam toplantı sayısı {int} olmalıdır")
    public void toplam_toplanti_sayisi_olmali(Integer beklenenToplam) {

        boolean eslesme = sorguSonuclari.stream()
                .anyMatch(satir -> ((Number) satir.get(1)).intValue() == beklenenToplam);

        Assert.assertTrue(" Toplam toplantı sayısı eşleşmedi!", eslesme);
    }

    @Then("Yüzdelik oran {double} olmalıdır")
    public void yuzdelik_oran_olmali(Double beklenenYuzde) {

        boolean eslesme = sorguSonuclari.stream()
                .anyMatch(satir ->
                        Math.abs(((Number) satir.get(2)).doubleValue() - beklenenYuzde) < 0.001
                );

        Assert.assertTrue(" Yüzdelik oran eşleşmedi!", eslesme);
    }


    }
