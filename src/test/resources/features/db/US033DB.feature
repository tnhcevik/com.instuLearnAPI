@DB_demo
@DB
Feature: DB Ürün Stok ve Durum Analizi
#
  @DB033TC01
  Scenario: Stokta Olan, Aktif ve Son 30 Günde Oluşturulmuş Ürünleri Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi stok miktari sifirdan fazla, aktif durumdaki ve son 30 gunde olusturulmus urunleri listeler ve urun bulunamadiginda bunu dogrular
    And database baglantisi kapatilir
