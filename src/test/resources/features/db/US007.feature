@DB_demo
@DB_US007
Feature: webinar sorgulama

  Scenario: start_date verilen webinar kaydinin id bilgisini dogrulama
    Given database baglantisi kurulur
    When webinars tablosunda start_date "1727814600" olan kaydin id bilgisi sorgulanir
    Then donen id degeri "1998" olmali
    And database baglantisi kapatilir