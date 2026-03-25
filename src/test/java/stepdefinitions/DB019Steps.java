package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class DB019Steps {

    @Then("Admin kullanicisi {string} tablosundaki {string} sutununa {string} ve {string} sutununa {string} ve {string} sutununa {string} ve {string} sutununa {string} degerlerini ekler ve tablonun son satirini yazdirir")
    public void adminKullanicisiTablosundakiSutununaVeSutununaVeSutununaVeSutununaDegerleriniEklerVeTablonunSonSatiriniYazdirir(String tableName, String col1, String val1, String col2, String val2, String col3, String val3, String col4, String val4) {
        // 1. Adım: Verileri tabloya ekle (INSERT)
        String insertQuery = "INSERT INTO " + tableName + " (" + col1 + ", " + col2 + ", " + col3 + ", " + col4 + ") VALUES ('" + val1 + "', '" + val2 + "', '" + val3 + "', '" + val4 + "')";
        int affectedRows = DB_Utils.executeUpdate(insertQuery);
        Assert.assertEquals("Veri ekleme başarısız oldu.", 1, affectedRows);
        System.out.println("Tabloya veri eklendi: " + val1 + ", " + val2 + ", " + val3 + ", " + val4);

        // 2. Adım: Eklenen son satırı bul ve yazdır
        // 'id' sütununun otomatik artan birincil anahtar olduğunu varsayıyoruz.
        String selectLastRowQuery = "SELECT * FROM " + tableName + " ORDER BY id DESC LIMIT 1";
        List<List<Object>> lastRow = DB_Utils.getQueryResultList(selectLastRowQuery);

        Assert.assertFalse("Eklenen son satır bulunamadı.", lastRow.isEmpty());
        System.out.println("--- Tablonun Son Satırı ---");
        System.out.println(lastRow.get(0));
        System.out.println("---------------------------");
    }

    @Then("Admin kullanicisi {string} tablosundaki sutun isimlerini ve ilk satirdaki icerikleri eslestirerek consola yazdirir")
    public void adminKullanicisiTablosundakiSutunIsimleriniVeIlkSatirdakiIcerikleriEslestirerekConsolaYazdirir(String tableName) {
        // 1. Adım: Sütun isimlerini al
        String columnNamesQuery = "SELECT * FROM " + tableName + " LIMIT 1";
        List<String> columnNames = DB_Utils.getColumnNames(columnNamesQuery);

        // 2. Adım: İlk satırdaki içerikleri al
        String firstRowQuery = "SELECT * FROM " + tableName + " LIMIT 1";
        List<List<Object>> firstRowData = DB_Utils.getQueryResultList(firstRowQuery);

        System.out.println("--- " + tableName + " Tablosu İlk Satır Detayları ---");
        if (firstRowData.isEmpty()) {
            System.out.println("Tabloda hiç veri bulunamadı.");
        } else {
            List<Object> row = firstRowData.get(0);
            for (int i = 0; i < columnNames.size(); i++) {
                System.out.println(columnNames.get(i) + ": " + row.get(i));
            }
        }
        System.out.println("-------------------------------------------------");
    }

    @Then("Admin kullanicisi {string} tablosuna asagidaki verileri ekler ve dogrular")
    public void adminKullanicisiTablosunaAsagidakiVerileriEklerVeDogrular(String tableName, DataTable dataTable) {
        // DataTable'dan veriyi Map olarak alıyoruz (ilk satır başlık, ikinci satır değerler)
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        // Değiştirilebilir bir HashMap kopyası oluşturuyoruz
        Map<String, String> rowData = new HashMap<>(data.get(0)); // Düzeltme burada!

        // UUID sütunu için dinamik değer üretme
        if (rowData.containsKey("uuid")) {
            String dynamicUUID = UUID.randomUUID().toString();
            rowData.put("uuid", dynamicUUID);
            System.out.println("Dinamik UUID oluşturuldu ve kullanıldı: " + dynamicUUID);
        }

        // Sütun isimlerini ve değerlerini ayırıyoruz
        StringBuilder columns = new StringBuilder();
        StringBuilder values = new StringBuilder();
        boolean first = true;

        for (Map.Entry<String, String> entry : rowData.entrySet()) {
            if (!first) {
                columns.append(", ");
                values.append(", ");
            }
            columns.append(entry.getKey());
            values.append("'").append(entry.getValue()).append("'"); // String değerler için tırnak ekle
            first = false;
        }

        // 1. Adım: Verileri tabloya ekle (INSERT)
        String insertQuery = "INSERT INTO " + tableName + " (" + columns.toString() + ") VALUES (" + values.toString() + ")";
        System.out.println("Çalıştırılan INSERT sorgusu: " + insertQuery); // Debug için
        int affectedRows = DB_Utils.executeUpdate(insertQuery);
        Assert.assertEquals("Veri ekleme başarısız oldu.", 1, affectedRows);
        System.out.println("Tabloya DataTable ile veri eklendi.");

        // 2. Adım: Eklenen son satırı bul ve yazdırarak doğrula
        // 'id' sütununun otomatik artan birincil anahtar olduğunu varsayıyoruz.
        String selectLastRowQuery = "SELECT * FROM " + tableName + " ORDER BY id DESC LIMIT 1";
        List<List<Object>> lastRow = DB_Utils.getQueryResultList(selectLastRowQuery);

        Assert.assertFalse("Eklenen son satır bulunamadı.", lastRow.isEmpty());
        System.out.println("--- DataTable ile Eklenen Son Satır ---");
        System.out.println(lastRow.get(0));
        System.out.println("---------------------------------------");
    }
}
