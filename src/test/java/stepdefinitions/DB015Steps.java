package stepdefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB015Steps {

    @Then("Admin kullanicisi {string} tablosunda {string} sutunu ve {string} sutunlarındaki degerleri birlestirerek stockda olmayan urunleri listeler yada consola {string} yazdırır")
    public void adminKullanicisiTablosundaSutunuVeSutunlarindakiDegerleriBirlestirerekStockdaOlmayanUrunleriListelerYadaConsolaYazdirir(String tableName, String unlimitedInvColumn, String invColumn, String notFoundMessage) {
        String query = "SELECT * FROM " + tableName + " WHERE " + unlimitedInvColumn + " = 0 AND " + invColumn + " = 0";
        List<List<Object>> outOfStockProducts = DB_Utils.getQueryResultList(query);

        if (outOfStockProducts.isEmpty()) {
            System.out.println(notFoundMessage);
        } else {
            System.out.println("--- Stokta Olmayan Ürünler ---");
            for (List<Object> product : outOfStockProducts) {
                System.out.println(product);
            }
            System.out.println("-----------------------------");
        }
    }

    @Then("Belirli bir siparisin islenmesi sirasinda {string}, bu siparise ait urunlerin stok adedinin {string} tablosundan guncellendigini dogrular")
    public void belirliBirSiparisinIslenmesiSirasindaBuSipariseAitUrunlerinStokAdedininTablosundanGuncellendiginiDogrular(String orderTable, String productTable) {
        // 1. Adım: Üzerinde çalışılacak uygun bir sipariş ve ürün bul
        String findOrderQuery = "SELECT id, product_id, quantity FROM " + orderTable + " WHERE status = 'pending' LIMIT 1";
        List<List<Object>> orderDetails = DB_Utils.getQueryResultList(findOrderQuery);

        Assert.assertFalse("Doğrulama için 'pending' durumunda uygun bir sipariş bulunamadı.", orderDetails.isEmpty());

        int orderId = (int) orderDetails.get(0).get(0);
        int productId = (int) orderDetails.get(0).get(1);
        int orderQuantity = (int) orderDetails.get(0).get(2);

        // 2. Adım: Sipariş ÖNCESİ stok miktarını al
        String getStockBeforeQuery = "SELECT inventory FROM " + productTable + " WHERE id = " + productId;
        int stockBefore = (int) DB_Utils.getCellValue(getStockBeforeQuery);
        System.out.println("İşlem Öncesi Stok: " + stockBefore);

        // 3. Adım: Siparişi işleme eylemini TİKLE (status'u güncelle)
        String updateOrderStatusQuery = "UPDATE " + orderTable + " SET status = 'completed' WHERE id = " + orderId;
        int affectedRows = DB_Utils.executeUpdate(updateOrderStatusQuery);
        Assert.assertEquals("Sipariş durumu güncellenemedi.", 1, affectedRows);
        System.out.println("Sipariş (ID: " + orderId + ") 'completed' olarak güncellendi. Stok düşme mantığı tetiklendi.");

        // 4. Adım: Sipariş SONRASI stok miktarını al
        String getStockAfterQuery = "SELECT inventory FROM " + productTable + " WHERE id = " + productId;
        int stockAfter = (int) DB_Utils.getCellValue(getStockAfterQuery);
        System.out.println("İşlem Sonrası Stok: " + stockAfter);

        // 5. Adım: Doğrulama
        int expectedStock = stockBefore - orderQuantity;
        Assert.assertEquals("Stok güncellemesi doğru çalışmıyor.", expectedStock, stockAfter);

        System.out.println("Doğrulama Başarılı: Stok adedi doğru şekilde güncellendi.");
        System.out.println(stockBefore + " - " + orderQuantity + " = " + stockAfter);
    }
}
