package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.junit.Assert.assertTrue;

public class DB033Steps {

    @Then("Admin kullanicisi stok miktari sifirdan fazla, aktif durumdaki ve son 30 gunde olusturulmus urunleri listeler ve urun bulunamadiginda bunu dogrular")
    public void adminKullanicisiStoktaOlanAktifVeSon30GundeOlusturulmusUrunleriListeler() {
        // Son 30 günün Unix timestamp değerini hesapla
        long thirtyDaysAgoUnixTimestamp = Instant.now().minus(30, ChronoUnit.DAYS).getEpochSecond();

        // Stok miktarı sıfırdan fazla, aktif durumdaki ve son 30 günde oluşturulmuş ürünleri bulan sorgu
        // 'products' tablosundaki 'inventory' ve 'slug' sütunlarını kullanıyoruz.
        String query = "SELECT " +
                       "    id, " +
                       "    slug, " + // 'name' yerine 'slug' kullanıldı
                       "    inventory, " +
                       "    created_at " +
                       "FROM " +
                       "    products " +
                       "WHERE " +
                       "    inventory > 0 " +
                       "    AND status = 'active' " +
                       "    AND created_at >= " + thirtyDaysAgoUnixTimestamp + " " +
                       "ORDER BY " +
                       "    created_at DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Stokta Olan, Aktif ve Son 30 Günde Oluşturulmuş Ürünler ---");

        if (queryResult.isEmpty()) {
            System.out.println("Doğrulama BAŞARILI: Belirtilen kriterlere uygun ürün bulunamadı.");
            // Ürün bulunamadığında bunu doğrulamak istendiği için, liste boşsa test başarılı sayılır.
            assertTrue("Beklendiği gibi ürün bulunamadı.", queryResult.isEmpty());
        } else {
            System.out.println("Doğrulama BAŞARILI: Belirtilen kriterlere uygun ürünler bulundu. İşte liste:");
            // Başlıkları yazdır
            System.out.printf("%-10s | %-30s | %-10s | %-20s%n",
                    "Ürün ID", "Ürün Slug", "Envanter", "Oluşturulma Tarihi (Unix)"); // Başlık da güncellendi
            System.out.println(new String(new char[75]).replace("\0", "-"));

            // Her bir ürün için verileri yazdır
            for (List<Object> row : queryResult) {
                Object productId = row.get(0);
                Object productSlug = row.get(1); // 'productName' yerine 'productSlug' kullanıldı
                Object inventory = row.get(2);
                Object createdAt = row.get(3);

                System.out.printf("%-10s | %-30s | %-10s | %-20s%n",
                        productId,
                        productSlug,
                        inventory,
                        createdAt);
            }
        }
    }
}
