package stepdefinitions;

import io.cucumber.java.en.Then;
import utilities.DB_utilities.DB_Utils; // Doğru paketi import ediyoruz

import java.util.List;

public class DB05Steps {

    @Then("Admin kullanicisi \"quizzes\" tablosundan \"pass_mark\" degeri 100 olan \"id\" numaralarini al ve \"quizzes_questions\" tablosunda aynı \"id\" degerinin \"grade\" ve \"type\" ve creator_id\" degerlerini consola yazdirir")
    public void adminKullanicisiQuizzesTablosundanPassMarkDegeri100OlanIdNumaralariniAlVeQuizzesQuestionsTablosundaAyniIdDegerininGradeVeTypeVeCreatorIdDegerleriniConsolaYazdirir() {
        String query = "SELECT qq.grade, qq.type, qq.creator_id " +
                       "FROM quizzes_questions AS qq " +
                       "JOIN quizzes AS q ON qq.quiz_id = q.id " + // Foreign key'in 'quiz_id' olduğunu varsayıyoruz
                       "WHERE q.pass_mark = 100";

        // DB_Utils sınıfındaki getQueryResultList metodunu kullanarak verileri alıyoruz.
        // Bu metot, List<List<Object>> döndürür. Her iç liste bir satırı temsil eder.
        List<List<Object>> queryResult = DB_Utils.getQueryResultList(query);

        System.out.println("--- Sorgu Sonuçları (pass_mark = 100 olan quizler için) ---");

        if (queryResult.isEmpty()) {
            System.out.println("Belirtilen kriterlere uygun kayıt bulunamadı.");
        } else {
            // Sorgudaki sütun sırasına göre (grade, type, creator_id) verileri yazdırıyoruz.
            for (List<Object> row : queryResult) {
                Object grade = row.get(0); // 1. sütun
                Object type = row.get(1);  // 2. sütun
                Object creatorId = row.get(2); // 3. sütun

                System.out.println(
                    "Grade: " + grade +
                    ", Type: " + type +
                    ", Creator ID: " + creatorId
                );
            }
        }
        // Bağlantı kapatma veya kaynak temizleme işlemi yapmıyoruz,
        // çünkü bu işlemlerin framework (Hooks) ve DB_Utils tarafından yönetildiğini varsayıyoruz.
    }
}
