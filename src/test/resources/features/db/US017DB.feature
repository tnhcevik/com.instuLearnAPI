@DB_demo
Feature: US017 DB Toplam Fiyat Dogrulamasi
  @DBUS017TC01
  Scenario: Belirli tarihte ve status/payment_method'da satilan urunlerin toplam fiyatini hesapla
    Given database baglantisi kurulur
    Then Admin kullanicisi "orders" tablosunda "created_at" sutnunda "1625996807" tarihinde olusturulan urun icin "status" stununda durumu"paid" ve "payment_method" sutununda durumu "credit" olan urunleri listelere ve toplam ucreti consola yazdirir
    And database baglantisi kapatilir
