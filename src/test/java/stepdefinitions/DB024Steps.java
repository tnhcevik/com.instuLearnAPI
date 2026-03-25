package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB024Steps {

    @Then("Admin kullanicisi webinarlari ogretmenlerine ve kategorilerine gore gruplandirir ve her gruptaki ortalama fiyat, toplam kapasite ve son guncellenme tarihini listeler")
    public void adminKullanicisiWebinarlariGruplandirirVeIstatistikleriListeler() {
        String query = "SELECT " +
                       "    teacher_id, " +
                       "    category_id, " +
                       "    COUNT(*) AS webinar_sayisi, " +
                       "    AVG(price) AS ortalama_fiyat, " +
                       "    SUM(capacity) AS toplam_kapasite, " +
                       "    MAX(updated_at) AS son_guncellenme_tarihi " +
                       "FROM " +
                       "    webinars " +
                       "GROUP BY " +
                       "    teacher_id, " +
                       "    category_id " +
                       "ORDER BY " +
                       "    webinar_sayisi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Webinarların Öğretmen ve Kategoriye Göre Gruplandırılmış İstatistikleri ---");

        if (queryResult.isEmpty()) {
            System.out.println("Gruplandırılacak veri bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-15s | %-15s | %-15s | %-20s | %-20s | %-25s%n",
                    "Teacher ID", "Category ID", "Webinar Sayısı", "Ortalama Fiyat", "Toplam Kapasite", "Son Güncellenme Tarihi");
            System.out.println(new String(new char[125]).replace("\0", "-"));

            // Her bir grup (satır) için verileri yazdır
            for (List<Object> row : queryResult) {
                Object teacherId = row.get(0);
                Object categoryId = row.get(1);
                Object webinarCount = row.get(2);
                Object avgPrice = row.get(3) != null ? row.get(3) : 0.0;
                Object totalCapacity = row.get(4) != null ? row.get(4) : 0;
                Object lastUpdate = row.get(5);

                System.out.printf("%-15s | %-15s | %-15s | %-20.2f | %-20s | %-25s%n",
                        teacherId,
                        categoryId,
                        webinarCount,
                        Double.parseDouble(avgPrice.toString()),
                        totalCapacity,
                        lastUpdate);
            }
        }
    }
}
