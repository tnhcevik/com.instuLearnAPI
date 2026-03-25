@DB_demo
@DB
Feature: DB Webinars Bekleme Listesi Analizi

  @DB025TC01
  Scenario: Public ve Bekleme Listesi Aktif Olan Webinarların Analizi
    Given database baglantisi kurulur
    Then Admin kullanicisi public olan ve bekleme listesi etkin olan webinarlarin ogretmen, baslama tarihi, fiyat ve kapasite bilgilerini listeler
    And Admin kullanicisi listelenen her webinar icin bekleme listesindeki kullanici sayisini dogrular ve yazdirir
    And database baglantisi kapatilir
