@DB_demo
@DB
Feature: users_zoom_api tablosuna veri ekleme ve güncelleme
  #US:users_zoom_api tablosuna bir veri ekleyip,eklenen verinin account_id degerini update ediniz.Update islemini gerceklestigini dogrulayiniz
  Background:
    Given Database baglantisi olusturulur
    And users tablosundan geçerli bir user_id alınır

  Scenario: Bir kullanıcıya ait Zoom API verisinin (jwt_token, api_key vb.) eklenmesi ve güncellenmesi kontrol edilir.

    When users_zoom_api tablosuna yeni bir kayıt eklenir
    And eklenen kaydın account_id değeri "123456789" olarak güncellenir
    Then kaydın account_id değerinin "123456789" olduğu doğrulanır
    And Database bağlantısı kapatılır