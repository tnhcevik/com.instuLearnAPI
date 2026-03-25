package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB023Steps {

    @Then("Admin kullanicisi kullanicilari dil ve para birimi tercihlerine gore gruplandirir ve her gruptaki toplam kullanici sayisi ile toplam komisyon miktarini listeler")
    public void adminKullanicisiKullanicilariDilVeParaBirimiTercihlerineGoreGruplandirir() {
        String query = "SELECT " +
                       "    language, " +
                       "    currency, " +
                       "    COUNT(*) AS toplam_kullanici_sayisi, " +
                       "    SUM(commission) AS toplam_komisyon_miktari " +
                       "FROM " +
                       "    users " +
                       "GROUP BY " +
                       "    language, " +
                       "    currency " +
                       "ORDER BY " +
                       "    toplam_kullanici_sayisi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Kullanıcıların Dil ve Para Birimi Tercihlerine Göre Gruplandırılmış İstatistikleri ---");

        if (queryResult.isEmpty()) {
            System.out.println("Gruplandırılacak veri bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-15s | %-15s | %-25s | %-25s%n",
                    "Language", "Currency", "Toplam Kullanıcı Sayısı", "Toplam Komisyon Miktarı");
            System.out.println(new String(new char[90]).replace("\0", "-"));

            // Her bir grup (satır) için verileri yazdır
            for (List<Object> row : queryResult) {
                Object language = row.get(0) != null ? row.get(0) : "NULL";
                Object currency = row.get(1) != null ? row.get(1) : "NULL";
                Object userCount = row.get(2);
                Object totalCommission = row.get(3) != null ? row.get(3) : 0.0;

                System.out.printf("%-15s | %-15s | %-25s | %-25.2f%n",
                        language,
                        currency,
                        userCount,
                        Double.parseDouble(totalCommission.toString()));
            }
        }
    }
}
