
Feature: Bir yönetici olarak API bağlantısı üzerinden coupons'a erişebilmek istiyorum.

  Scenario: US046 TC01 GET SORGUSU COPUPONS
  /api/coupons endpoint'ine gecerli authorization bilgileri ile
  bir GET request gönderildiginde dönen status code'in 200
  ve response body'deki remark bilgisinin "success" oldugu dogrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/coupons" path parametrelerini olusturur.
    When api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.

    @GET161
    Scenario: US046 TC02 GET SORGUSU BELIRLI ID
    id(x) olaninin response body'de donen bilgileri
    (creator_id, title, discount_type, source, code, percent, amount, max_amount,
    minimum_order, count, user_type, product_type, for_first_purchase,
    status, expired_at, created_at) doğrulanmalı.
      Given Api kullanicisi baseUrl olusturur
      When Api kullanicisi Id'si 7 olan coupon icin bir get sorgusu yapar
      Then donen status code degerinin 200 oldugunu dogrular
      And response body'deki "data.creator_id" degerinin 1 oldugunu dogrular
      And response body'deki "data.title" degerinin "Black Friday" oldugunu dogrular
      And response body'deki "data.discount_type" degerinin "percentage" oldugunu dogrular
      And response body'deki "data.source" degerinin "course" oldugunu dogrular
      And response body'deki "data.code" degerinin "BLK2021" oldugunu dogrular
      # ARKADASLAR YUKARIDAKI ("data.xxxx" degerinin "yyyyy" oldugunu dogrular) hepsi icin sadece bir step var.

  # //<! Buradan yukarısı gitHub da kayıtlı degisiklik yapma


 @US046_TC03
  Scenario: US046 TC03 - Geçersiz yetkilendirme ile kuponları getir
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/coupons" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.









