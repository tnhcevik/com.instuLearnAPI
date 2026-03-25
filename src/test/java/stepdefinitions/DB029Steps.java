package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB029Steps {

    @Then("Admin kullanicisi {string} tablosundaki her bir siparis durumunun kac kez meydana geldigini listeler")
    public void adminKullanicisiTablosundakiSiparisDurumlariniListeler(String tableName) {
        // Her bir sipariş durumunun (status) kaç kez tekrarlandığını sayan sorgu
        String query = "SELECT " +
                       "    status, " +
                       "    COUNT(*) AS tekrar_sayisi " +
                       "FROM " +
                       "    " + tableName + " " +
                       "WHERE " +
                       "    status IS NOT NULL " + // Durumu null olanları hariç tut
                       "GROUP BY " +
                       "    status " +
                       "ORDER BY " +
                       "    tekrar_sayisi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Sipariş Durumlarının Tekrar Sayıları ---");

        if (queryResult.isEmpty()) {
            System.out.println("Raporlanacak sipariş durumu verisi bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-20s | %-20s%n",
                    "Sipariş Durumu", "Tekrar Sayısı");
            System.out.println(new String(new char[45]).replace("\0", "-"));

            // Her bir satır için verileri yazdır
            for (List<Object> row : queryResult) {
                Object status = row.get(0);
                Object count = row.get(1);

                System.out.printf("%-20s | %-20s%n",
                        status,
                        count);
            }
        }
    }
}
