package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

import static org.junit.Assert.assertFalse;

public class DB031Steps {

    @Then("Admin kullanicisi ortalama puani 3'ten dusuk olan bir urunun degerlendirme istatistiklerini dogrular")
    public void adminKullanicisiDusukPuanliUrunIstatistikleriniDogrular() {
        // Ortalama puanı 3'ten düşük olan bir ürün bulup onun istatistiklerini getiren sorgu
        String query = "SELECT " +
                       "    product_id, " +
                       "    COUNT(*) AS toplam_degerlendirme, " +
                       "    AVG(rates) AS ortalama_puan, " +
                       "    MAX(rates) AS en_yuksek_puan, " +
                       "    MIN(rates) AS en_dusuk_puan " +
                       "FROM " +
                       "    product_reviews " +
                       "WHERE " +
                       "    status = 'active' " + // Sadece aktif değerlendirmeleri dikkate al
                       "GROUP BY " +
                       "    product_id " +
                       "HAVING " +
                       "    ortalama_puan < 3 " + // Sadece ortalama puanı 3'ten düşük olanları filtrele
                       "ORDER BY " +
                       "    ortalama_puan ASC " + // En düşük puanlıyı en üste getir
                       "LIMIT 1"; // Sadece bir tane örnek al

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Ortalama Puanı 3'ten Düşük Olan Ürün İstatistikleri ---");

        // Doğrulama: Sorgu sonucunda ortalama puanı 3'ten düşük bir ürün bulundu mu?
        assertFalse("Doğrulama BAŞARISIZ: Ortalama puanı 3'ten düşük olan aktif bir ürün değerlendirmesi bulunamadı.", queryResult.isEmpty());

        System.out.println("Doğrulama BAŞARILI: Ortalama puanı 3'ten düşük en az bir ürün bulundu. İşte ilk örnek:");

        // Gelen tek satırlık veriyi al
        List<Object> reviewStats = queryResult.get(0);
        Object productId = reviewStats.get(0);
        Object totalReviews = reviewStats.get(1);
        Object avgRate = reviewStats.get(2);
        Object maxRate = reviewStats.get(3);
        Object minRate = reviewStats.get(4);

        // Bilgileri konsola yazdır
        System.out.printf("%-15s | %-25s | %-20s | %-20s | %-20s%n",
                "Ürün ID", "Toplam Değerlendirme", "Ortalama Puan", "En Yüksek Puan", "En Düşük Puan");
        System.out.println(new String(new char[115]).replace("\0", "-"));
        System.out.printf("%-15s | %-25s | %-20.2f | %-20s | %-20s%n",
                productId, totalReviews, Double.parseDouble(avgRate.toString()), maxRate, minRate);
    }
}
