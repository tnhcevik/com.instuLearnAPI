@DB_demo
@DB
Feature: verifacitons tablosuna veri ekleyip silme
  #US:
  Background:
    Given Database baglantisi olusturulur
    And users tablosundan geçerli bir user_id alınır


    Scenario: verifacitons tablosuna veri ekleyip dogrulandiktan sonra verinin ayni tabloda silinebilmesi
      When verifications tablosuna yeni bir kayıt eklenir
      Then verinin basariyla eklendigi dogrulanir
      And  basariyla eklenen verinin tablodan silinebildigi dogrulanir
      And Database bağlantısı kapatılır
