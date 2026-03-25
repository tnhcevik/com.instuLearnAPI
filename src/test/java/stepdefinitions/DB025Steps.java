package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB025Steps {

    private List<List<Object>> webinarList; // Webinarları saklamak için

    @Then("Admin kullanicisi public olan ve bekleme listesi etkin olan webinarlarin ogretmen, baslama tarihi, fiyat ve kapasite bilgilerini listeler")
    public void adminKullanicisiPublicVeBeklemeListesiEtkinWebinarlariListeler() {
        String query = "SELECT id, teacher_id, start_date, price, capacity " +
                       "FROM webinars " +
                       "WHERE private = 0 AND enable_waitlist = 1"; // private=0 (public), enable_waitlist=1 (etkin)

        webinarList = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Public ve Bekleme Listesi Aktif Olan Webinarlar ---");

        if (webinarList.isEmpty()) {
            System.out.println("Belirtilen kriterlere uygun webinar bulunamadı.");
        } else {
            System.out.printf("%-10s | %-15s | %-15s | %-15s | %-15s%n",
                    "Webinar ID", "Teacher ID", "Start Date", "Price", "Capacity");
            System.out.println(new String(new char[85]).replace("\0", "-"));

            for (List<Object> row : webinarList) {
                System.out.printf("%-10s | %-15s | %-15s | %-15s | %-15s%n",
                        row.get(0), row.get(1), row.get(2), row.get(3), row.get(4));
            }
        }
    }

    @And("Admin kullanicisi listelenen her webinar icin bekleme listesindeki kullanici sayisini dogrular ve yazdirir")
    public void adminKullanicisiBeklemeListesindekiKullaniciSayisiniDogrular() {
        if (webinarList == null || webinarList.isEmpty()) {
            System.out.println("\nDoğrulanacak webinar bulunmadığı için bu adım atlandı.");
            return;
        }

        System.out.println("\n--- Webinarların Bekleme Listesi Kullanıcı Sayıları ---");
        System.out.printf("%-15s | %-30s%n", "Webinar ID", "Bekleme Listesindeki Kişi Sayısı");
        System.out.println(new String(new char[50]).replace("\0", "-"));

        for (List<Object> webinar : webinarList) {
            Object webinarId = webinar.get(0);
            String countQuery = "SELECT COUNT(*) FROM waitlists WHERE webinar_id = " + webinarId;

            // getQueryResultList tek bir sonuç (COUNT) için de kullanılabilir.
            List<List<Object>> result = DB_Utils.getQueryResultList(countQuery);
            
            Object userCount = 0;
            if (!result.isEmpty() && !result.get(0).isEmpty()) {
                userCount = result.get(0).get(0);
            }

            System.out.printf("%-15s | %-30s%n", webinarId, userCount);
        }
    }

}
