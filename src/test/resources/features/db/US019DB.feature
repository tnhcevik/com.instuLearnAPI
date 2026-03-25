
Feature: US019 DB Veri Ekleme ve Son Satir Dogrulamasi
  @DBUS019TC01
  Scenario: Failed_jobs tablosuna veri ekle ve son satiri yazdir
    Given database baglantisi kurulur
    Then Admin kullanicisi "failed_jobs" tablosundaki "connection" sutununa "hello world1" ve "payload" sutununa "video" ve "queue" sutununa "whatsUp" ve "failed_at" sutununa "Jul 10, 2025, 10:33:35 PM" degerlerini ekler ve tablonun son satirini yazdirir
    And database baglantisi kapatilir
    
  @DBUS019TC02
  Scenario: Tablonun sutun isimlerini ve ilk satirdaki icerikleri eslestirerek yazdir
    Given database baglantisi kurulur
    Then Admin kullanicisi "failed_jobs" tablosundaki sutun isimlerini ve ilk satirdaki icerikleri eslestirerek consola yazdirir
    And database baglantisi kapatilir
    
  @DB019TC03
  Scenario: Failed_jobs tablosuna DataTable ile veri ekle ve dogrula
    Given database baglantisi kurulur
    Then Admin kullanicisi "failed_jobs" tablosuna asagidaki verileri ekler ve dogrular
      | uuid                                 | connection         | queue        | payload                                                         | exception                                    | failed_at           |
      | 37fb011b-4b82-47d6-971b-9008715fzbs3 | totam_perspiciatis | Vagram_queue | App\Jobs\ExampleJobjava.lang.RuntimeException: Bir hata oluştu! | java.lang.RuntimeException: Bir hata oluştu! | 2025-11-28 00:33:11 |
    And database baglantisi kapatilir

     # uuid degerini sakın degistirme testin içinde bağlı değerleri var.
     # gerçi dinamik ama ne olur olmaz
