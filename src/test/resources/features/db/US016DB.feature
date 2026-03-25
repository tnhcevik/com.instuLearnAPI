
Feature: US016 DB Stok Guncelleme Dogrulamasi
  @DBUS016TC01
  Scenario: Siparis islendiginde stok adedinin guncellenmesi
    Given database baglantisi kurulur
    Then Admin, bir siparis islendiginde "product_orders" ve "products" tablolarini kullanarak stok guncellemesini dogrular
    And database baglantisi kapatilir
    # buradaki test başarılı bir şekilde geçiyor fakt test ormanında failed

