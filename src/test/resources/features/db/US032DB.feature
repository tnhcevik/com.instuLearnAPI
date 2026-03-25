@DB_demo
@DB
Feature: DB Destek Departmanı Analizi

  @DB032TC01
  Scenario: Departmanlara Göre Destek Talebi Sayılarını ve Durumlarını Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi her departman icin destek taleplerinin sayisini ve durumunu departman basliklari ve ID'leri bazinda gruplayarak listeler
    And database baglantisi kapatilir
