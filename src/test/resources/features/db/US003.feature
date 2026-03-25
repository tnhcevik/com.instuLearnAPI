Feature: Product Orders with Gifts

  Background: Database connection
    * Veritabanı bağlantısı kuruldu

  @US_003ProductOrders
  Scenario: Ürün siparişlerine ait hediye bilgilerini listele
    When ProductOrders ve Gifts tablolarını birleştirerek siparişlere ait hediye bilgilerini getir
    Then Sipariş ve hediye bilgileri boş olmamalıdır
