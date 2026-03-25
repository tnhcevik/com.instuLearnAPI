@DB_demo
@DB
Feature: DB Ürün Değerlendirme Analizi

  @DB031TC01
  Scenario: Düşük Puanlı Ürün Değerlendirmelerini Doğrulama
    Given database baglantisi kurulur
    Then Admin kullanicisi ortalama puani 3'ten dusuk olan bir urunun degerlendirme istatistiklerini dogrular
    And database baglantisi kapatilir
