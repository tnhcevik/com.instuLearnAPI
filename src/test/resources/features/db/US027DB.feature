@DB_demo
@DB
Feature: DB Ürün Satış Analizi

  @DB027TC01
  Scenario: Her Satıcının En Çok Satılan Ürünlerini Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi her saticinin en cok satilan urunlerini ve bu urunlerin toplam satis miktarini listeler
    And database baglantisi kapatilir
