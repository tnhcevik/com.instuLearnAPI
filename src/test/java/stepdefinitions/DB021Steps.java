package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DB021Steps {

    private List<String> columnNames;
    private Map<String, String> dataToUpdate;

    @And("Admin kullanicisi consola yazdirmak istedigi sutunlari hazirlar")
    public void admin_kullanicisi_consola_yazdirmak_istedigi_sutunlari_hazirlar(DataTable dataTable) {
        columnNames = new ArrayList<>();
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            columnNames.add(row.get("sutunAdi"));
        }
    }

    @Then("Admin kullanicisi {string} tablosundan istenilen sutunlari consola yazdirir")
    public void admin_kullanicisi_tablosundan_istenilen_sutunlari_consola_yazdirir(String tableName) {
        if (columnNames == null || columnNames.isEmpty() || columnNames.get(0) == null) {
            System.out.println("Yazdırılacak sütun bulunamadı veya .feature dosyasındaki DataTable başlığı hatalı.");
            return; // çalışamyı keser
        }

        String columns = String.join(", ", columnNames);
        String query = "SELECT " + columns + " FROM " + tableName;
        System.out.println("Çalıştırılan Sorgu: " + query);

        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println(String.join("\t|\t", columnNames));
        System.out.println("----------------------------------------------------");

        for (List<Object> row : queryResult) {
            List<String> rowAsString = new ArrayList<>();
            for (Object cell : row) {
                rowAsString.add(cell != null ? cell.toString() : "NULL");
            }
            System.out.println(String.join("\t|\t", rowAsString));
        }
    }

    @And("Admin kullanicisi guncellemek istedigi sutun ve degerleri hazirlar")
    public void admin_kullanicisi_guncellemek_istedigi_sutun_ve_degerleri_hazirlar(DataTable dataTable) {
        // Bu adım artık sadece veriyi olduğu gibi alır, formatlama yapmaz.
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        dataToUpdate = new HashMap<>();
        for (Map<String, String> row : rows) {
            dataToUpdate.put(row.get("sutunAdi"), row.get("deger"));
        }
    }

    @Then("Admin kullanicisi {string} tablosundaki son 10 kaydi gunceller")
    public void admin_kullanicisi_tablosundaki_son_10_kaydi_gunceller(String tableName) {
        if (dataToUpdate == null || dataToUpdate.isEmpty()) {
            System.out.println("Güncellenecek veri bulunamadı.");
            return;
        }

        String subQuery = "SELECT id FROM " + tableName + " ORDER BY id DESC LIMIT 10";
        List<Object> idsToUpdate = DB_Utils.getQueryResultList(subQuery)
                .stream()
                .map(row -> row.get(0))
                .collect(Collectors.toList());

        if (idsToUpdate.isEmpty()) {
            System.out.println("Güncellenecek kayıt bulunamadı.");
            return;
        }

        // --- YENİ VE KESİN ÇÖZÜM ---
        List<String> setClauses = new ArrayList<>();
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Map.Entry<String, String> entry : dataToUpdate.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String finalValue;

            // 1. Değer "dd.MM.yyyy" formatında bir tarih mi?
            if (value != null && value.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
                try {
                    LocalDate date = LocalDate.parse(value, inputFormatter);
                    finalValue = "'" + date.format(outputFormatter) + "'"; // 'YYYY-MM-DD'
                } catch (DateTimeParseException e) {
                    // Eğer formata uyup da geçersiz bir tarih ise (örn: 99.99.9999), metin olarak ekle
                    finalValue = "'" + value + "'";
                }
            }
            // 2. Tarih değilse, tam sayı mı?
            else if (value != null && value.matches("-?\\d+")) {
                finalValue = value; // Tırnaksız
            }
            // 3. Değilse, normal bir metindir.
            else {
                finalValue = "'" + value + "'"; // Tırnaklı
            }
            setClauses.add(key + " = " + finalValue);
        }

        String finalSetClause = String.join(", ", setClauses);
        String ids = idsToUpdate.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        String updateQuery = "UPDATE " + tableName + " SET " + finalSetClause + " WHERE id IN (" + ids + ")";
        System.out.println("Çalıştırılan Güncelleme Sorgusu: " + updateQuery);

        int affectedRows = DB_Utils.executeUpdate(updateQuery);
        System.out.println("Başarıyla güncellenen satır sayısı: " + affectedRows);
    }
}