package stepdefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import utilities.DB_utilities.DB_Utils;

import java.util.List;

public class DB013Steps {

    @Then("{string} tablosusunun {string} sutununda {string} ve {string} rolleri dışında bir şey olmadigi dogrulanir")
    public void tablosusununSutunundaVeRolleriDisindaBirSeyOlmadigiDogrulanir(String tableName, String columnName, String role1, String role2) {
        // 1. SQL sorgusunu oluştur
        String query = "SELECT COUNT(*) FROM " + tableName + " WHERE " + columnName + " NOT IN ('" + role1 + "', '" + role2 + "')";

        // 2. Sorguyu çalıştır ve sonucu al
        Object result = DB_Utils.getCellValue(query);

        // 3. Dönen sonucun "0" olduğunu doğrula
        long count = 0;
        if (result instanceof Number) {
            count = ((Number) result).longValue();
        } else if (result != null) {
            count = Long.parseLong(result.toString());
        }

        Assert.assertEquals("Tabloda beklenmeyen roller bulundu.", 0, count);
    }

    @Then("{string} tablosundaki {string} sutunu degerleri consola yazdirilir")
    public void tablosundakiSutunuDegerleriConsolaYazdirilir(String tableName, String columnName) {
        // SQL sorgusu
        // SELECT DISTINCT role FROM become_instructors;

        // 1. SQL sorgusunu oluştur
        String query = "SELECT " + columnName + " FROM " + tableName;

        // 2. Sorguyu çalıştır ve sonuçları al
        List<List<Object>> resultList = DB_Utils.getQueryResultList(query);

        // 3. Sonuçları konsola yazdır
        System.out.println("--- " + tableName + " tablosundaki " + columnName + " sütunu değerleri ---");
        for (List<Object> row : resultList) {
            // Her satırda tek bir sütun bekliyoruz
            if (!row.isEmpty()) {
                System.out.println(row.get(0));
            }
        }
        System.out.println("----------------------------------------------------");
    }

    @Then("Tester {string} tablosundaki {string} sutunundaki degerleri {string} olarak listeler")
    public void testerTablosundakiSutunundakiDegerleriOlarakListeler(String tableName, String columnName, String listType) {
        String query;

        // "tekrarsiz" parametresine göre sorguyu oluştur
        if (listType.equalsIgnoreCase("tekrarsiz")) {
            query = "SELECT DISTINCT " + columnName + " FROM " + tableName;
            System.out.println("--- " + tableName + " tablosundaki " + columnName + " sütununun TEKRARSIZ değerleri ---");
        } else {
            // Gelecekte "tümü" gibi başka seçenekler eklenirse diye bir varsayılan durum
            query = "SELECT " + columnName + " FROM " + tableName;
            System.out.println("--- " + tableName + " tablosundaki " + columnName + " sütununun TÜM değerleri ---");
        }

        // Sorguyu çalıştır ve sonuçları al
        List<List<Object>> resultList = DB_Utils.getQueryResultList(query);

        // Sonuçları konsola yazdır
        for (List<Object> row : resultList) {
            if (!row.isEmpty()) {
                System.out.println(row.get(0));
            }
        }
        System.out.println("----------------------------------------------------");
    }


    @Then("Admin kullanicisi {string} tablosunda {string} sütününda degeri {string} olan satirlari getirir")
    public void admin_kullanicisi_tablosunda_sütününda_degeri_olan_satirlari_getirir(String tableName, String columnName, String value) {
        String query = "SELECT * FROM " + tableName + " WHERE " + columnName + " = '" + value + "'";
        List<List<Object>> resultList = DB_Utils.getQueryResultList(query);

        System.out.println("--- " + tableName + " tablosunda " + columnName + " degeri '" + value + "' olan satirlar ---");
        for (List<Object> row : resultList) {
            System.out.println(row);
        }
        System.out.println("----------------------------------------------------");
    }

    @Then("Admin kullanicisi {string} tablosunda {string} sutununda degeri {string} olan satir sayisini getirir")
    public void adminKullanicisiTablosundaSutunundaDegeriOlanSatirSayisiniGetirir(String tableName, String columnName, String value) {
        String query = "SELECT COUNT(*) FROM " + tableName + " WHERE " + columnName + " = '" + value + "'";
        Object result = DB_Utils.getCellValue(query);
        System.out.println(tableName + " tablosunda " + columnName + " degeri '" + value + "' olan satir sayisi: " + result);
    }

    @Then("Admin kullanicisi {string} tablosundaki {string} sutununda {string} yazan kaydin {string} sutunundaki degeri getirir")
    public void adminKullanicisiTablosundakiSutunundaYazanKaydinSutunundakiDegeriGetirir(String tableName, String whereColumn, String whereValue, String selectColumn) {
        String query = "SELECT " + selectColumn + " FROM " + tableName + " WHERE " + whereColumn + " = '" + whereValue + "'";
        Object result = DB_Utils.getCellValue(query);
        System.out.println(tableName + " tablosunda " + whereColumn + " degeri '" + whereValue + "' olan kaydin " + selectColumn + " degeri: " + result);
    }

    @Then("Admin kullanicisi {string} tablosunda bulunan {string} sutunu ve {string} sutunu ve {string} sutunlarının bulundugu ozet tablo getirir")
    public void adminKullanicisiTablosundaBulunanSutunuVeSutunuVeSutunlarininBulunduguOzetTabloGetirir(String tableName, String column1, String column2, String column3) {
        String query = "SELECT " + column1 + ", " + column2 + ", " + column3 + " FROM " + tableName;
        List<List<Object>> resultList = DB_Utils.getQueryResultList(query);

        System.out.println("--- " + tableName + " Ozet Tablosu (" + column1 + ", " + column2 + ", " + column3 + ") ---");
        // Sütun başlıklarını formatlı yazdır
        System.out.printf("%-10s | %-10s | %-15s%n", column1, column2, column3);
        System.out.println("-------------------------------------------");

        // Satırları formatlı yazdır
        for (List<Object> row : resultList) {
            System.out.printf("%-10s | %-10s | %-15s%n", row.get(0), row.get(1), row.get(2));
        }
        System.out.println("-------------------------------------------");
    }

    @Then("Admin kullanicisi {string} tablosundaki sutun basliklarini listeler")
    public void adminKullanicisiTablosundakiSutunBasliklariniListeler(String tableName) {
        // Sorguyu sadece sütun isimlerini almak için optimize ediyoruz
        String query = "SELECT * FROM " + tableName + " LIMIT 1";
        List<String> columnNames = DB_Utils.getColumnNames(query);

        System.out.println("--- " + tableName + " Tablosu Sütun Başlıkları ---");
        for (String columnName : columnNames) {
            System.out.println(columnName);
        }
        System.out.println("---------------------------------------");
    }

    @Then("Admin kullanicisi {string} tablosusunun {string} sutununda {string} ve {string} rolleri dışında bir şey  {string} consola {string} ve {string} ise diger rolleri listleler")
    public void adminKullanicisiTablosusununSutunundaVeRolleriDisindaBirSeyConsolaVeIseDigerRolleriListleler(String tableName, String columnName, String role1, String role2, String yoksa, String successMessage, String var) {
        String query = "SELECT DISTINCT " + columnName + " FROM " + tableName + " WHERE " + columnName + " NOT IN ('" + role1 + "', '" + role2 + "')";
        List<List<Object>> otherRolesList = DB_Utils.getQueryResultList(query);

        if (otherRolesList.isEmpty()) {
            System.out.println(successMessage);
        } else {
            System.out.println("Doğrulama Başarısız: Tabloda belirtilenler dışında roller bulundu:");
            for (List<Object> row : otherRolesList) {
                if (!row.isEmpty()) {
                    System.out.println("- " + row.get(0));
                }
            }
        }
    }




}
