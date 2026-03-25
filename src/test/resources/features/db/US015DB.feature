@DB_demo
  Feature:

    @DBUS015TCX
    Scenario:
      Given database baglantisi kurulur
      Then Admin kullanicisi "product_orders" tablosundaki sutun basliklarini listeler
      And database baglantisi kapatilir

     @DBUS015TC01
    Scenario:
      Given database baglantisi kurulur
      Then Admin kullanicisi "products" tablosunda "unlimited_inventory" sutunu ve "inventory" sutunlarındaki degerleri birlestirerek stockda olmayan urunleri listeler yada consola "stockda bulunmayam urun yok" yazdırır
      And database baglantisi kapatilir
