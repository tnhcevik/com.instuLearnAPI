@DB_demo
Feature: US020 DB Veri Silme
  @DB020TC01
  Scenario: Failed_jobs tablosundan dinamik olarak olusturulan bir UUID ile bir veri silme
    Given database baglantisi kurulur
    Then Admin kullanicisi "failed_jobs" tablosundan dinamik olarak olusturulan bir UUID ile bir veri siler
    And database baglantisi kapatilir
