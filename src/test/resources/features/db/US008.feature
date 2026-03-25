@DB_demo
@DB_US008
Feature: kullanici onay sorgulama

  Scenario: finansal ve taksit onayi yapilmis kullanicilari dogrulama

    Given database baglantisi kurulur
    When users tablosunda finansal ve taksit onayi yapilmis kullanicilar sorgulanir
    Then donen kullanici listesi bos olmamali
    And database baglantisi kapatilir