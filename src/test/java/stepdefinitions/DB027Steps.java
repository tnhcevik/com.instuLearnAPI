package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB027Steps {

    @Then("Admin kullanicisi her saticinin en cok satilan urunlerini ve bu urunlerin toplam satis miktarini listeler")
    public void adminKullanicisiHerSaticininEnCokSatilanUrunleriniListeler() {
        // Bu sorgu, her satıcının en çok satılan ürününü bulmak için window fonksiyonlarını kullanır.
        String query = "WITH RankedSales AS (" +
                       "    SELECT " +
                       "        seller_id, " +
                       "        product_id, " +
                       "        SUM(quantity) AS toplam_satis_miktari, " +
                       "        ROW_NUMBER() OVER(PARTITION BY seller_id ORDER BY SUM(quantity) DESC) as rn " +
                       "    FROM " +
                       "        product_orders " +
                       "    WHERE " +
                       "        status = 'success' " + // Sadece başarılı satışları say
                       "    GROUP BY " +
                       "        seller_id, product_id" +
                       ") " +
                       "SELECT " +
                       "    seller_id, " +
                       "    product_id, " +
                       "    toplam_satis_miktari " +
                       "FROM " +
                       "    RankedSales " +
                       "WHERE " +
                       "    rn = 1 " +
                       "ORDER BY " +
                       "    seller_id";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Her Satıcının En Çok Satılan Ürünü ve Satış Miktarı ---");

        if (queryResult.isEmpty()) {
            System.out.println("Analiz edilecek satış verisi bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-15s | %-15s | %-25s%n",
                    "Satıcı ID", "Ürün ID", "Toplam Satış Miktarı");
            System.out.println(new String(new char[65]).replace("\0", "-"));

            // Her bir satır için verileri yazdır
            for (List<Object> row : queryResult) {
                Object sellerId = row.get(0);
                Object productId = row.get(1);
                Object totalQuantity = row.get(2);

                System.out.printf("%-15s | %-15s | %-25s%n",
                        sellerId,
                        productId,
                        totalQuantity);
            }
        }
    }
}
