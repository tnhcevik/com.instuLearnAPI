@DB_demo
Feature: quizzes tablosunda limitli soruları ve soru sayısını gosteren sorguyu
  yazıp id'sini dogrulayınız.

  @DB04TC01
  Scenario: Sutun Bilgilerini Dinamik Olarak Yazdirma
    Given database baglantisi kurulur
    And Admin kullanicisi consola yazdirmak istedigi sutunlari hazirlar
      | sutunAdi                    |
      | id                          |
      | display_limited_questions   |
      | display_number_of_questions |
    Then Admin kullanicisi "quizzes" tablosundan istenilen sutunlari consola yazdirir
    And database baglantisi kapatilir