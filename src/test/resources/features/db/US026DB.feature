@DB_demo
@DB
Feature: DB Webinars İçerik Analizi

  @DB026TC01
  Scenario: Webinarları Sertifika ve İndirilebilirlik Durumuna Göre Gruplama
    Given database baglantisi kurulur
    Then Admin kullanicisi webinarlari sertifika ve indirilebilirlik durumuna gore gruplandirir ve her grubun toplam webinar sayisini, ortalama fiyatini ve en erken baslangic tarihini listeler
    And database baglantisi kapatilir
