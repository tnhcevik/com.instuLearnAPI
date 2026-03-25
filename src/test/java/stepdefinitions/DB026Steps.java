package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB026Steps {

    @Then("Admin kullanicisi webinarlari sertifika ve indirilebilirlik durumuna gore gruplandirir ve her grubun toplam webinar sayisini, ortalama fiyatini ve en erken baslangic tarihini listeler")
    public void adminKullanicisiWebinarlariSertifikaVeIndirilebilirlikDurumunaGoreGruplandirir() {
        String query = "SELECT " +
                       "    certificate, " +
                       "    downloadable, " +
                       "    COUNT(*) AS toplam_webinar_sayisi, " +
                       "    AVG(price) AS ortalama_fiyat, " +
                       "    MIN(start_date) AS en_erken_baslangic_tarihi " +
                       "FROM " +
                       "    webinars " +
                       "GROUP BY " +
                       "    certificate, " +
                       "    downloadable " +
                       "ORDER BY " +
                       "    toplam_webinar_sayisi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Webinarların Sertifika ve İndirilebilirlik Durumuna Göre Gruplandırılmış İstatistikleri ---");

        if (queryResult.isEmpty()) {
            System.out.println("Gruplandırılacak veri bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-15s | %-18s | %-25s | %-20s | %-25s%n",
                    "Sertifika", "İndirilebilir", "Toplam Webinar Sayısı", "Ortalama Fiyat", "En Erken Başlangıç Tarihi");
            System.out.println(new String(new char[115]).replace("\0", "-"));

            // Her bir grup (satır) için verileri yazdır
            for (List<Object> row : queryResult) {
                Object certificate = row.get(0);
                Object downloadable = row.get(1);
                Object webinarCount = row.get(2);
                Object avgPrice = row.get(3) != null ? row.get(3) : 0.0;
                Object earliestStartDate = row.get(4) != null ? row.get(4) : "N/A";

                System.out.printf("%-15s | %-18s | %-25s | %-20.2f | %-25s%n",
                        (Boolean.parseBoolean(certificate.toString()) ? "Evet" : "Hayır"),
                        (Boolean.parseBoolean(downloadable.toString()) ? "Evet" : "Hayır"),
                        webinarCount,
                        Double.parseDouble(avgPrice.toString()),
                        earliestStartDate);
            }
        }
    }
}
