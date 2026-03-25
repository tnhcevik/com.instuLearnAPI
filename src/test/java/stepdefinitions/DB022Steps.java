package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB022Steps {

    @Then("Admin kullanicisi \"users\" tablosundan \"financial_approval\" almıs ve \"installment_approval\" almıs ve \"enable_registration_bonus\" almıs kullaniclarin listesini konsola yazdirir")
    public void adminKullanicisiBelirtilenOnaylariAlmisKullanicilariListeler() {
        // Belirtilen üç onayı da almış kullanıcıları seçen sorgu
        String query = "SELECT id, full_name, email " +
                       "FROM users " +
                       "WHERE financial_approval = 1 " +
                       "AND installment_approval = 1 " +
                       "AND enable_registration_bonus = 1";

        // DB_Utils sınıfındaki getQueryResultList metodunu kullanarak verileri al
        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("--- Tüm Onayları Almış Kullanıcılar (financial, installment, registration_bonus) ---");

        if (queryResult.isEmpty()) {
            System.out.println("Belirtilen kriterlere uygun kullanıcı bulunamadı.");
        } else {
            // Sonuçları daha okunaklı bir formatta yazdırmak için başlık ekleyelim
            System.out.printf("%-10s | %-25s | %-30s%n", "USER ID", "FULL NAME", "EMAIL");
            System.out.println("----------------------------------------------------------------------");

            // Her bir satırı (kullanıcıyı) dönüp bilgileri yazdır
            for (List<Object> row : queryResult) {
                Object id = row.get(0);        // Sorgudaki 1. sütun (id)
                Object fullName = row.get(1);  // Sorgudaki 2. sütun (full_name)
                Object email = row.get(2);     // Sorgudaki 3. sütun (email)

                System.out.printf("%-10s | %-25s | %-30s%n", id, fullName, email);
            }
        }
    }

    @Then("Admin kullanicisi \"users\" tablosunu onay durumlarina gore gruplandirir ve her gruptaki ortalama bonus miktari ile kullanici sayisini listeler")
    public void adminKullanicisiUsersTablosunuOnayDurumlarinaGoreGruplandirir() {
        String query = "SELECT " +
                       "    financial_approval, " +
                       "    installment_approval, " +
                       "    enable_registration_bonus, " +
                       "    AVG(registration_bonus_amount) AS ortalama_bonus_miktari, " +
                       "    COUNT(*) AS toplam_kullanici_sayisi " +
                       "FROM " +
                       "    users " +
                       "GROUP BY " +
                       "    financial_approval, " +
                       "    installment_approval, " +
                       "    enable_registration_bonus " +
                       "ORDER BY " +
                       "    toplam_kullanici_sayisi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Kullanıcıların Onay Durumlarına Göre Gruplandırılmış İstatistikleri ---");

        if (queryResult.isEmpty()) {
            System.out.println("Gruplandırılacak veri bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-20s | %-22s | %-27s | %-25s | %-20s%n",
                    "Financial Approval", "Installment Approval", "Enable Registration Bonus", "Ortalama Bonus Miktarı", "Toplam Kullanıcı Sayısı");
            System.out.println(new String(new char[130]).replace("\0", "-"));

            // Her bir grup (satır) için verileri yazdır
            for (List<Object> row : queryResult) {
                System.out.printf("%-20s | %-22s | %-27s | %-25.2f | %-20d%n",
                        row.get(0),
                        row.get(1),
                        row.get(2),
                        (row.get(3) != null) ? Double.parseDouble(row.get(3).toString()) : 0.0,
                        Long.parseLong(row.get(4).toString()));
            }
        }
    }
}
