package stepdefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.UUID;

public class DB020Steps {

    @Then("Admin kullanicisi {string} tablosundan dinamik olarak olusturulan bir UUID ile bir veri siler")
    public void adminKullanicisiTablosundanDinamikOlarakOlusturulanBirUUIDIleBirVeriSiler(String tableName) {
        // 1. Adım: Silinecek veriyi oluştur (UUID dinamik olarak üretilecek)
        String dynamicUUID = UUID.randomUUID().toString();
        String connection = "test_connection";
        String queue = "test_queue";
        String payload = "test_payload";
        String exception = "test_exception";
        String failedAt = "2025-12-31 23:59:59"; // Geçerli bir tarih formatı

        String insertQuery = String.format(
                "INSERT INTO %s (uuid, connection, queue, payload, exception, failed_at) VALUES ('%s', '%s', '%s', '%s', '%s', '%s')",
                tableName, dynamicUUID, connection, queue, payload, exception, failedAt
        );
        int affectedRowsInsert = DB_Utils.executeUpdate(insertQuery);
        Assert.assertEquals("Veri ekleme başarısız oldu.", 1, affectedRowsInsert);
        System.out.println("Test için dinamik UUID ile veri eklendi: " + dynamicUUID);

        // 2. Adım: Eklenen verinin gerçekten var olduğunu doğrula (isteğe bağlı ama iyi bir pratik)
        String checkQuery = "SELECT COUNT(*) FROM " + tableName + " WHERE uuid = '" + dynamicUUID + "'";
        long countBeforeDelete = (long) DB_Utils.getCellValue(checkQuery);
        Assert.assertEquals("Eklenen veri bulunamadı.", 1L, countBeforeDelete);
        System.out.println("Eklenen veri silme öncesi doğrulandı.");

        // 3. Adım: UUID'yi kullanarak veriyi sil
        String deleteQuery = "DELETE FROM " + tableName + " WHERE uuid = '" + dynamicUUID + "'";
        int affectedRowsDelete = DB_Utils.executeUpdate(deleteQuery);
        Assert.assertEquals("Veri silme başarısız oldu.", 1, affectedRowsDelete);
        System.out.println("UUID: " + dynamicUUID + " ile veri başarıyla silindi.");

        // 4. Adım: Verinin silindiğini doğrula
        long countAfterDelete = (long) DB_Utils.getCellValue(checkQuery);
        Assert.assertEquals("Veri silme sonrası hala bulunuyor.", 0L, countAfterDelete);
        System.out.println("Veri silme sonrası doğrulandı: Kayıt bulunamadı.");
    }
}
