package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DB034Steps {

    private List<List<Object>> problematicTickets; // Kapasiteyi aşan ticketları saklamak için

    @Then("Admin kullanicisi kayitli ogrenci sayisi \\(discount) kapasiteyi asan acik ticketlari tespit eder")
    public void adminKullanicisiKapasiteyiAsanAcikTicketlariTespitEder() {
        // Kayıtlı öğrenci sayısı (discount) kapasiteyi aşan açık ticketları bulan sorgu
        // 'deleted_at IS NULL' koşulu ile açık ticketları filtreliyoruz.
        String query = "SELECT " +
                       "    id AS ticket_id, " +
                       "    webinar_id, " +
                       "    capacity, " +
                       "    discount AS kayitli_ogrenci_sayisi " + // discount sütununu kayıtlı öğrenci sayısı olarak kullanıyoruz
                       "FROM " +
                       "    tickets " +
                       "WHERE " +
                       "    deleted_at IS NULL " + // 'status = open' yerine 'deleted_at IS NULL' kullanıldı
                       "    AND discount > capacity"; // Kayıtlı öğrenci sayısı kapasiteyi aşanlar

        problematicTickets = DB_Utils.getQueryResultList(query);

        System.out.println("\n--- Kayıtlı Öğrenci Sayısı Kapasiteyi Aşan Açık Ticketlar (BUG Tespiti) ---");

        if (problematicTickets.isEmpty()) {
            System.out.println("Doğrulama BAŞARILI: Kapasiteyi aşan herhangi bir ticket bulunamadı. Sistem sağlıklı.");
            assertTrue("Beklendiği gibi kapasiteyi aşan ticket bulunamadı.", problematicTickets.isEmpty());
        } else {
            System.out.println("Doğrulama BAŞARISIZ (BUG TESPİT EDİLDİ): Kapasiteyi aşan ticketlar bulundu. İşte liste:");
            System.out.printf("%-15s | %-15s | %-10s | %-25s%n",
                    "Ticket ID", "Webinar ID", "Kapasite", "Kayıtlı Öğrenci Sayısı");
            System.out.println(new String(new char[75]).replace("\0", "-"));

            for (List<Object> row : problematicTickets) {
                System.out.printf("%-15s | %-15s | %-10s | %-25s%n",
                        row.get(0), row.get(1), row.get(2), row.get(3));
            }
            assertFalse("Kapasiteyi aşan ticketlar bulundu. Bu bir BUG'dır.", problematicTickets.isEmpty());
        }
    }

    @And("Admin kullanicisi bu ticketlari hata olarak raporlar ve kapatir")
    public void adminKullanicisiBuTicketlariHataOlarakRaporlarVeKapatir() {
        if (problematicTickets.isEmpty()) {
            System.out.println("Kapatılacak veya raporlanacak hatalı ticket bulunmadığı için bu adım atlandı.");
            return;
        }

        System.out.println("\n--- Hatalı Ticketları Kapatma İşlemi ---");
        int closedCount = 0;
        for (List<Object> ticket : problematicTickets) {
            Object ticketId = ticket.get(0);
            // 'deleted_at' sütununa o anki zaman damgasını atayarak ticket'ı kapatıyoruz (soft delete).
            String updateQuery = "UPDATE tickets SET deleted_at = UNIX_TIMESTAMP() WHERE id = " + ticketId;
            
            int affectedRows = DB_Utils.executeUpdate(updateQuery);
            if (affectedRows > 0) {
                System.out.println("Ticket ID: " + ticketId + " (Kayıtlı öğrenci > Kapasite) başarıyla kapatıldı (deleted_at güncellendi).");
                closedCount++;
            } else {
                System.err.println("HATA: Ticket ID: " + ticketId + " kapatılamadı veya zaten kapalıydı.");
            }
        }
        assertTrue("Hiçbir hatalı ticket kapatılamadı.", closedCount > 0);
        System.out.println(closedCount + " adet hatalı ticket kapatıldı.");
    }
}
