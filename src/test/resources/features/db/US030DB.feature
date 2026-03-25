@DB_demo
@DB
Feature: DB Webinars ve Öğretmen Analizi

  @DB030TC01
  Scenario: En Yüksek Kapasiteli Webinar ve Öğretmen Bilgilerini Doğrulama
    Given database baglantisi kurulur
    Then Admin kullanicisi kapasitesi en yuksek olan webinarin bilgilerini ve ogretmenin adini dogrular
    And database baglantisi kapatilir
