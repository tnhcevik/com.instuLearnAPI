
@DB_demo
Feature:quizzes_questions tablosundaki soruları (questions)
  quizzes tablosuyla birleştirerek quizzes tablosundaki pass_mark değeri
  100 olan quizleri listeleyip listedeki quiz_idleri dogrulayın
  @DB05TC01
  Scenario: Son 10 Kullaniciya Ban Tarihlerini Ekleme
    Given database baglantisi kurulur
    And Admin kullanicisi guncellemek istedigi sutun ve degerleri hazirlar
      | sutunAdi  | deger |
      | pass_mark | 100   |
    Then Admin kullanicisi "quizzes" tablosundaki son 10 kaydi gunceller
    And database baglantisi kapatilir


  @DB05TC02
  Scenario:
    Given database baglantisi kurulur
    Then Admin kullanicisi "quizzes" tablosundan "pass_mark" degeri 100 olan "id" numaralarini al ve "quizzes_questions" tablosunda aynı "id" degerinin "grade" ve "type" ve creator_id" degerlerini consola yazdirir
    And database baglantisi kapatilir




































