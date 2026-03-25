@DB_demo
@DB
Feature: DB Webinars Analizi

  @DB024TC01
  Scenario: Webinarları Öğretmen ve Kategoriye Göre Gruplayarak İstatistiklerini Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi webinarlari ogretmenlerine ve kategorilerine gore gruplandirir ve her gruptaki ortalama fiyat, toplam kapasite ve son guncellenme tarihini listeler
    And database baglantisi kapatilir
