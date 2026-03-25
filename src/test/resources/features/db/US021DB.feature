@DB_demo
Feature: DB US021 Kullanici Banlama Islemleri

  @DB21TC01preCondition
  Scenario: Tablonun sutun isimlerini ve ilk satirdaki icerikleri eslestirerek yazdir
    Given database baglantisi kurulur
    Then Admin kullanicisi "users" tablosundaki sutun isimlerini ve ilk satirdaki icerikleri eslestirerek consola yazdirir
    And database baglantisi kapatilir

  @DB021TC01preCondition
  Scenario: Sutun Bilgilerini Dinamik Olarak Yazdirma
    Given database baglantisi kurulur
    And Admin kullanicisi consola yazdirmak istedigi sutunlari hazirlar
      | sutunAdi     |
      | id           |
      | full_name    |
      | ban          |
      | ban_start_at |
      | ban_end_at   |
    Then Admin kullanicisi "users" tablosundan istenilen sutunlari consola yazdirir
    And database baglantisi kapatilir

  @DB021TC02preCondition
  Scenario: Son 10 Kullaniciya Ban Tarihlerini Ekleme
    Given database baglantisi kurulur
    And Admin kullanicisi guncellemek istedigi sutun ve degerleri hazirlar
      | sutunAdi     | deger      |
      | ban_start_at | 1597826952 |
      | ban_end_at   | 1597826952 |
      | ban          | 1          |
    Then Admin kullanicisi "users" tablosundaki son 10 kaydi gunceller
    And database baglantisi kapatilir
