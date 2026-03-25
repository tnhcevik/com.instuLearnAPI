Feature: became_instructors tablosunda verileri doğrulmak
@D
  Scenario: become_instructors tablosunda veri işleme
    Given database baglantisi kurulur
    Then "become_instructors" tablosusunun "role" sutununda "teacher"ve "organization" rolleri dışında bir şey olmadıgi dogrulanir
     And database baglantisi kapatilir

 @US014
  Scenario: become_instructors tablosunda istenen sutundaki degerleerin listelenemesi
    Given database baglantisi kurulur
    Then  "become_instructors" tablosundaki "role" sutunu degerleri consola yazdirilir
    And database baglantisi kapatilir


  @US013TC04
  Scenario: role sutunundaki degerleri benzersiz olarak sorgulamak
    Given database baglantisi kurulur
    Then "become_insturctors" tablosundaki "role" sutunundaki degerleri "tekrarsiz" olarak listeler
    And database baglantisi kapatilir


  @DBUS013TC01
  Scenario: become_instructors tablosundan deger cekmek
    Given database baglantisi kurulur
    Then Admin kullanicisi "become_instructors" tablosunda "status" sütününda degeri "accept" olan satirlari getirir
    Given database baglantisi kurulur

  @DBUS013TC02
  Scenario: become_instructors tablosunda deger saydırmma
    Given database baglantisi kurulur
    Then Admin kullanicisi "become_instructors" tablosunda "status" sutununda degeri "accept" olan satir sayisini getirir
    And database baglantisi kapatilir


  @DBUS013TC03
  Scenario: become_instructors tablosundan çapraz sorgu yapmak
    Given database baglantisi kurulur
    Then Admin kullanicisi "become_instructors" tablosundaki "description" sutununda "I taught design in London for two years." ve yazan  "user_id" sutunundan id numarasını getirir
    And  database baglantisi kapatilir



