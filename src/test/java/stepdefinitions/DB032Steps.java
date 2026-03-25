package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB032Steps {

    @Then("Admin kullanicisi her departman icin destek taleplerinin sayisini ve durumunu departman basliklari ve ID'leri bazinda gruplayarak listeler")
    public void adminKullanicisiDepartmanDestekTalepleriniListeler() {
        // Her departman için destek taleplerinin sayısını ve durumunu listeleyen sorgu
        String query = "SELECT " +
                       "    sdt.title AS department_title, " +
                       "    s.department_id, " +
                       "    s.status, " +
                       "    COUNT(s.id) AS talep_sayisi " +
                       "FROM " +
                       "    supports AS s " +
                       "JOIN " +
                       "    support_department_translations AS sdt ON s.department_id = sdt.support_department_id " +
                       "WHERE " +
                       "    sdt.locale = 'en' " + // Sadece İngilizce departman başlıklarını al
                       "GROUP BY " +
                       "    sdt.title, s.department_id, s.status " +
                       "ORDER BY " +
                       "    sdt.title, talep_sayisi DESC";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Departmanlara Göre Destek Talebi Sayıları ve Durumları ---");

        if (queryResult.isEmpty()) {
            System.out.println("Raporlanacak destek talebi verisi bulunamadı.");
        } else {
            // Başlıkları yazdır
            System.out.printf("%-25s | %-15s | %-15s | %-15s%n",
                    "Departman Başlığı", "Departman ID", "Durum", "Talep Sayısı");
            System.out.println(new String(new char[75]).replace("\0", "-"));

            // Her bir grup (satır) için verileri yazdır
            for (List<Object> row : queryResult) {
                Object departmentTitle = row.get(0);
                Object departmentId = row.get(1);
                Object status = row.get(2);
                Object requestCount = row.get(3);

                System.out.printf("%-25s | %-15s | %-15s | %-15s%n",
                        departmentTitle,
                        departmentId,
                        status,
                        requestCount);
            }
        }
    }
}
