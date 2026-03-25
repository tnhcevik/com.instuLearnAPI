@DB_demo
@DB
Feature: DB Ticket Kapasite ve Durum Yönetimi

  @DB034TC01
  Scenario: Kayıtlı Öğrenci Sayısı Kapasiteyi Aşan Ticketları Tespit Etme ve Kapatma
    Given database baglantisi kurulur
    Then Admin kullanicisi kayitli ogrenci sayisi (discount) kapasiteyi asan acik ticketlari tespit eder
    And Admin kullanicisi bu ticketlari hata olarak raporlar ve kapatir
    And database baglantisi kapatilir
