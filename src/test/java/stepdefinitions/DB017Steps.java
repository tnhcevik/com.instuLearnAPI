package stepdefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB017Steps {

    @Then("Admin kullanicisi {string} tablosunda {string} sutnunda {string} tarihinde olusturulan urun icin {string} stununda durumu{string} ve {string} sutununda durumu {string} olan urunleri listelere ve toplam ucreti consola yazdirir")
    public void adminKullanicisiTablosundaSutnundaTarihindeOlusturulanUrunIcinStunundaDurumuVeSutunundaDurumuOlanUrunleriListelereVeToplamUcretiConsolaYazdirir(String tableName, String dateColumn, String dateValue, String statusColumn, String statusValue, String paymentMethodColumn, String paymentMethodValue) {
        // Varsayılan olarak 'product_id' ve 'amount' sütunlarını kullanıyoruz.
        // Eğer 'orders' tablonuzda ürün adı için farklı sütun adları varsa lütfen belirtin.
        String productIdentifierColumn = "id"; // Ürün adı/tanımlayıcısı için yer tutucu
        String priceColumn = "amount"; // Bireysel ürün fiyatı için yer tutucu (düzeltildi)

        String query = "SELECT " + productIdentifierColumn + ", " + priceColumn + " FROM " + tableName +
                       " WHERE " + dateColumn + " = " + dateValue +
                       " AND " + statusColumn + " = '" + statusValue + "'" +
                       " AND " + paymentMethodColumn + " = '" + paymentMethodValue + "'";

        List<List<Object>> productList = DB_Utils.getQueryResultList(query);

        double totalPrice = 0.0;

        if (productList.isEmpty()) {
            System.out.println("Belirtilen kriterlere uyan ürün bulunamadı.");
        } else {
            System.out.println("--- Belirtilen Kriterlere Uyan Ürünler ---");
            for (List<Object> product : productList) {
                String productName = product.get(0).toString();
                // Veritabanından gelen değerin Number tipinde olduğunu varsayarak double'a çeviriyoruz.
                double productPrice = ((Number) product.get(1)).doubleValue();
                System.out.println("Ürün Id: " + productName + ", Fiyatı: " + productPrice);
                totalPrice += productPrice;
            }
            System.out.println("------------------------------------------");
            System.out.println("Toplam Ücret: " + totalPrice);
        }
        Assert.assertFalse("Belirtilen kriterlere uyan ürün bulunamadı.", productList.isEmpty());
    }
}
