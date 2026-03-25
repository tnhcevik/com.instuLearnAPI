package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class DB028Steps {

    @Then("Admin kullanicisi en yuksek satis yapan saticinin kimligini ve toplam satis sayisini dogrular")
    public void adminKullanicisiEnYuksekSatisYapanSaticiyiDogrular() {
        // GÖREV: En çok satış işlemi (transaction) yapan satıcıyı bulmak.
        // YAKLAŞIM: 'sales' tablosu her bir satış işlemini temsil ettiği için,
        // sayımı bu tablo üzerinden yapmak en doğru sonucu verir.
        String query = "SELECT " +
                       "    seller_id, " +
                       "    COUNT(id) AS toplam_satis_sayisi " + // Her satıcının toplam satış işlemi sayısını sayar.
                       "FROM " +
                       "    sales " + // Sayım için 'product_orders' yerine doğrudan 'sales' tablosu kullanılır.
                       "WHERE " +
                       "    seller_id IS NOT NULL AND refund_at IS NULL " + // Satıcısı belli olan ve iade edilmemiş satışlar.
                       "GROUP BY " +
                       "    seller_id " +
                       "ORDER BY " +
                       "    toplam_satis_sayisi DESC " + // En çok satış yapana göre sırala.
                       "LIMIT 1"; // Sadece en üstteki satırı al.

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- En Yüksek Satış Yapan Satıcı (İşlem Sayısına Göre) ---");

        // Doğrulama 1: Sorgunun bir sonuç döndürdüğünü onayla.
        assertFalse("En yüksek satış yapan satıcı bilgisi bulunamadı. 'sales' tablosu boş olabilir.", queryResult.isEmpty());

        List<Object> topSellerInfo = queryResult.get(0);
        Object sellerId = topSellerInfo.get(0);
        Object totalSales = topSellerInfo.get(1);

        // Doğrulama 2: Dönen verinin geçerli olduğunu onayla.
        assertNotNull("Satıcı ID'si null geldi.", sellerId);
        assertNotNull("Toplam satış sayısı null geldi.", totalSales);

        // Sonucu raporla
        System.out.printf("%-20s | %-20s%n", "En İyi Satıcı ID", "Toplam Satış Sayısı");
        System.out.println(new String(new char[45]).replace("\0", "-"));
        System.out.printf("%-20s | %-20s%n", sellerId, totalSales);
        System.out.println("\nDoğrulama başarılı: En yüksek satış yapan satıcı bulundu ve bilgileri geçerli.");
    }

    @Then("Admin kullanicisi her saticinin toplam satis adedini ve toplam satis tutarini raporlar")
    public void adminKullanicisiHerSaticininToplamSatisAdediniVeTutariniRaporlar() {
        // Bu sorgu, doğrudan 'sales' tablosunu kullanarak her satıcının toplam satış adedini ve tutarını hesaplar.
        String query = "SELECT " +
                       "    seller_id, " +
                       "    COUNT(id) AS toplam_satis_adedi, " +
                       "    SUM(amount) AS toplam_satis_tutari " +
                       "FROM " +
                       "    sales " +
                       "WHERE " +
                       "    seller_id IS NOT NULL AND refund_at IS NULL " + // Satıcısı belli olan ve iade edilmemiş satışlar
                       "GROUP BY " +
                       "    seller_id " +
                       "ORDER BY " +
                       "    toplam_satis_adedi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Satıcıların Toplam Satış Adedi ve Tutar Raporu ---");

        if (queryResult.isEmpty()) {
            System.out.println("Raporlanacak satış verisi bulunamadı.");
        } else {
            System.out.printf("%-15s | %-20s | %-20s%n",
                    "Satıcı ID", "Toplam Satış Adedi", "Toplam Satış Tutarı");
            System.out.println(new String(new char[65]).replace("\0", "-"));

            for (List<Object> row : queryResult) {
                Object sellerId = row.get(0);
                Object salesCount = row.get(1);
                Object totalAmount = row.get(2) != null ? row.get(2) : 0.0;

                System.out.printf("%-15s | %-20s | %-20.2f%n",
                        sellerId,
                        salesCount,
                        Double.parseDouble(totalAmount.toString()));
            }
        }
    }
}
