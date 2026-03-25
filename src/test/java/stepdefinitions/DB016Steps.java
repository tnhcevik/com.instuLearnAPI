package stepdefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB016Steps {

    @Then("Admin, bir siparis islendiginde {string} ve {string} tablolarini kullanarak stok guncellemesini dogrular")
    public void adminBirSiparisIslendigindeVeTablolariniKullanarakStokGuncellemesiniDogrular(String orderTable, String productTable) {
        // 1. Adım: Üzerinde çalışılacak uygun bir sipariş ve ürün bul
        // Stoğu sınırlı olan ve en az bir adet 'pending' siparişi olan bir ürün seçiyoruz.
        String findOrderQuery = "SELECT po.id, po.product_id, po.quantity " +
                                "FROM " + orderTable + " po " +
                                "JOIN " + productTable + " p ON po.product_id = p.id " +
                                "WHERE po.status = 'pending' AND p.unlimited_inventory = 0 " +
                                "LIMIT 1";
        List<List<Object>> orderDetails = DB_Utils.getQueryResultList(findOrderQuery);

        Assert.assertFalse("Doğrulama için 'pending' durumunda ve stoğu sınırlı bir ürüne ait sipariş bulunamadı.", orderDetails.isEmpty());

        int orderId = ((Number) orderDetails.get(0).get(0)).intValue();
        int productId = ((Number) orderDetails.get(0).get(1)).intValue();
        int orderQuantity = ((Number) orderDetails.get(0).get(2)).intValue();

        System.out.println("Test için seçilen Sipariş ID: " + orderId + ", Ürün ID: " + productId + ", Sipariş Adedi: " + orderQuantity);

        // 2. Adım: Sipariş ÖNCESİ stok miktarını al
        String getStockBeforeQuery = "SELECT inventory FROM " + productTable + " WHERE id = " + productId;
        int stockBefore = ((Number) DB_Utils.getCellValue(getStockBeforeQuery)).intValue();
        System.out.println("İşlem Öncesi Stok: " + stockBefore);

        // 3. Adım: Siparişi işleme eylemini TİKLE (status'u 'success' yap)
        String updateOrderStatusQuery = "UPDATE " + orderTable + " SET status = 'success' WHERE id = " + orderId;
        int affectedRows = DB_Utils.executeUpdate(updateOrderStatusQuery);
        Assert.assertEquals("Sipariş durumu güncellenemedi.", 1, affectedRows);
        System.out.println("Sipariş (ID: " + orderId + ") 'success' olarak güncellendi. Stok düşme mantığı tetiklendi.");

        // 4. Adım: Sipariş SONRASI stok miktarını al
        String getStockAfterQuery = "SELECT inventory FROM " + productTable + " WHERE id = " + productId;
        int stockAfter = ((Number) DB_Utils.getCellValue(getStockAfterQuery)).intValue();
        System.out.println("İşlem Sonrası Stok: " + stockAfter);

        // 5. Adım: Doğrulama
        int expectedStock = stockBefore - orderQuantity;
        Assert.assertEquals("Stok güncellemesi doğru çalışmıyor!", expectedStock, stockAfter);

        System.out.println("✓ Doğrulama Başarılı: Stok adedi doğru şekilde güncellendi.");
        System.out.println(stockBefore + " - " + orderQuantity + " = " + stockAfter);
    }
}
