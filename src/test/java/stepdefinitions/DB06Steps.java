package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DB06Steps {

    private Map<String, String> supportData;

    @And("Admin kullanicisi {string} tablosuna eklemek icin asagidaki verileri hazirlar")
    public void adminKullanicisiTablosunaEklemekIcinAsagidakiVerileriHazirlar(String tableName, DataTable dataTable) {
        // DataTable'ı Map'e çeviriyoruz. Bu Map'i sonraki adımlarda kullanacağız.
        supportData = dataTable.asMap(String.class, String.class);
        System.out.println("Hazırlanan Veri: " + supportData);
    }

    @Then("Admin kullanicisi hazirlanan verilerle {string} tablosuna yeni bir kayit ekler")
    public void adminKullanicisiHazirlananVerilerleTablosunaYeniBirKayitEkler(String tableName) {
        // Sütun isimlerini Map'in keySet'inden al
        String columns = String.join(", ", supportData.keySet());

        // Sayısal olması muhtemel sütunların listesi
        List<String> numericColumns = Arrays.asList("user_id", "webinar_id", "department_id", "created_at", "updated_at");

        // Değerleri, sayısal ise tırnaksız, metinsel ise tırnaklı olacak şekilde formatla
        String values = supportData.entrySet().stream()
                .map(entry -> numericColumns.contains(entry.getKey()) ? entry.getValue() : "'" + entry.getValue() + "'")
                .collect(Collectors.joining(", "));

        String query = String.format("INSERT INTO %s (%s) VALUES (%s)", tableName, columns, values);

        System.out.println("Çalıştırılan Sorgu: " + query);

        // DB_Utils ile sorguyu çalıştır ve etkilenen satır sayısını kontrol et
        int affectedRows = DB_Utils.executeUpdate(query);
        assertTrue("Kayıt eklenirken hata oluştu, etkilenen satır sayısı 0.", affectedRows > 0);
    }

    @And("Admin kullanicisi kaydin basariyla eklendigini dogrular")
    public void adminKullanicisiKaydinBasariylaEklendiginiDogrular() {
        // Eklenen kaydı doğrulamak için bir SELECT sorgusu çalıştır.
        // user_id ve webinar_id sayısal olduğu için WHERE clause'da tırnak kullanılmaz.
        String validationQuery = "SELECT * FROM supports WHERE user_id = " + supportData.get("user_id") +
                                 " AND webinar_id = " + supportData.get("webinar_id");

        System.out.println("Doğrulama Sorgusu: " + validationQuery);
        List<List<Object>> result = DB_Utils.getQueryResultList(validationQuery);

        // Sonucun boş olmaması, kaydın veritabanında var olduğunu gösterir.
        assertFalse("Eklenen kayıt veritabanında bulunamadı.", result.isEmpty());
        System.out.println("Doğrulama başarılı: Kayıt veritabanında bulundu.");
    }
}
