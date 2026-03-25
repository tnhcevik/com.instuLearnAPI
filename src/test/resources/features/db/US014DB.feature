@DB_demo
Feature:



  @DBUS014TC02 @DBUS014TC01
  Scenario:
    Given database baglantisi kurulur
    Then "become_instructors" tablosusunun "role" sutununda "teacher" ve "organization" rolleri dışında bir şey olmadigi dogrulanir
    And database baglantisi kapatilir
  Scenario:
    Given database baglantisi kurulur
    Then Admin kullanicisi "become_instructors" tablosusunun "role" sutununda "teacher" ve "organization" rolleri dışında bir şey  "yoksa" consola " belirtilenler dışında role bulunmuyor" ve "var" ise diger rolleri listleler
    And database baglantisi kapatilir


  @DBUS014TC03
  Scenario:
    Given database baglantisi kurulur
    Then Admin kullanicisi "become_instructors" tablosunda bulunan "id" sutunu ve "user_id" sutunu ve "status" sutunlarının bulundugu ozet tablo getirir
    And database baglantisi kapatilir