@DB_demo
@DB
Feature: DB Kullanıcı Tercihleri Analizi

  @DB023TC01
  Scenario: Kullanıcıları Dil ve Para Birimi Tercihlerine Göre Gruplandırma
    Given database baglantisi kurulur
    Then Admin kullanicisi kullanicilari dil ve para birimi tercihlerine gore gruplandirir ve her gruptaki toplam kullanici sayisi ile toplam komisyon miktarini listeler
    And database baglantisi kapatilir
