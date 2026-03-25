package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class DB030Steps {

    @Then("Admin kullanicisi kapasitesi en yuksek olan webinarin bilgilerini ve ogretmenin adini dogrular")
    public void adminKullanicisiEnYuksekKapasiteliWebinarinBilgileriniDogrular() {
        // Kapasitesi en yüksek webinarı ve o webinarın öğretmeninin adını bulan sorgu
        String query = "SELECT " +
                       "    w.id AS webinar_id, " +
                       "    w.slug AS webinar_slug, " +
                       "    w.capacity, " +
                       "    u.full_name AS teacher_name " +
                       "FROM " +
                       "    webinars AS w " +
                       "JOIN " +
                       "    users AS u ON w.teacher_id = u.id " +
                       "WHERE " +
                       "    w.capacity IS NOT NULL " + // Kapasitesi null olmayanları dikkate al
                       "ORDER BY " +
                       "    w.capacity DESC " +
                       "LIMIT 1";

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- En Yüksek Kapasiteli Webinar ve Öğretmen Bilgileri ---");

        // 1. Doğrulama: Sorgu sonucunda bir veri geldi mi?
        assertFalse("En yüksek kapasiteli webinar bilgisi bulunamadı.", queryResult.isEmpty());

        // Gelen tek satırlık veriyi al
        List<Object> topWebinarInfo = queryResult.get(0);
        Object webinarId = topWebinarInfo.get(0);
        Object webinarSlug = topWebinarInfo.get(1);
        Object capacity = topWebinarInfo.get(2);
        Object teacherName = topWebinarInfo.get(3);

        // 2. Doğrulama: Gelen verinin içeriği null değil mi?
        assertNotNull("Webinar ID'si null geldi.", webinarId);
        assertNotNull("Webinar slug'ı null geldi.", webinarSlug);
        assertNotNull("Kapasite null geldi.", capacity);
        assertNotNull("Öğretmen adı null geldi.", teacherName);

        // Bilgileri konsola yazdır
        System.out.printf("%-15s | %-30s | %-15s | %-25s%n",
                "Webinar ID", "Webinar Slug", "Kapasite", "Öğretmen Adı");
        System.out.println(new String(new char[95]).replace("\0", "-"));
        System.out.printf("%-15s | %-30s | %-15s | %-25s%n",
                webinarId, webinarSlug, capacity, teacherName);
        System.out.println("\nDoğrulama başarılı: En yüksek kapasiteli webinar ve öğretmen bilgileri bulundu ve geçerli.");
    }
}
