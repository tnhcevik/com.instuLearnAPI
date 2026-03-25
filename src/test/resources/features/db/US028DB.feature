@DB_demo
@DB
Feature: DB Satıcı Performans Analizi
# products_orders ve sales tablolarının birleşimi
  @DB028TC01
  Scenario: En Yüksek Satış Yapan Satıcıyı Doğrulama
    Given database baglantisi kurulur
    Then Admin kullanicisi en yuksek satis yapan saticinin kimligini ve toplam satis sayisini dogrular
    And database baglantisi kapatilir

  @DB028TC02
  Scenario: Satıcıların Satış Performansını Raporlama
    Given database baglantisi kurulur
    Then Admin kullanicisi her saticinin toplam satis adedini ve toplam satis tutarini raporlar
    And database baglantisi kapatilir

