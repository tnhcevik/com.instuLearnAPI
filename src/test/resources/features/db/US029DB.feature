@DB_demo
@DB
Feature: DB Sipariş Durum Analizi

  @DB029TC01
  Scenario: Sipariş Durumlarının Sayısını Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi "product_orders" tablosundaki her bir siparis durumunun kac kez meydana geldigini listeler
    And database baglantisi kapatilir
