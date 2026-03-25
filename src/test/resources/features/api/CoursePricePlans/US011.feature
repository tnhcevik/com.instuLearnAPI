
Feature: Bir yönetici olarak API bağlantısı üzerinden course price plans'e erişebilmek istiyorum.

  @US011_TC001
  Scenario: /api/pricePlans endpoint'ine gecerli authorization bilgileri ile bir GET request gönderildiginde
  dönen status code'in 200 ve response body'deki remark bilgisinin "success" oldugu dogrulanmali.


    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/pricePlans" path parametrelerini olusturur.
    When api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.


  @US011_TC002
  Scenario: id(x) olaninin response body'de donen bilgileri
  (creator_id, webinar_id, bundle_id, start_date, end_date, discount, capacity, order,
  created_at, updated_at, deleted_at, title, id, ticket_id, locale, title) doğrulanmalı.

    Given Api kullanicisi baseUrl olusturur
    When Api kullanicisi Id'si 31 olan coupon icin bir get sorgusu yapar
    Then donen status code degerinin 200 oldugunu dogrular
    And response body'deki "data.creator_id" degerinin 864 oldugunu dogrular
    And response body'deki "data.webinar_id" degerinin 2003 oldugunu dogrular
    And response body'deki "data.bundle_id" degerinin "null" oldugunu dogrular
    And response body'deki "data.start_date" degerinin 1719792000 oldugunu dogrular
    And response body'deki "data.end_date" degerinin 1722384000 oldugunu dogrular
    And response body'deki "data.discount" degerinin 25 oldugunu dogrular
    And response body'deki "data.capacity" degerinin 55 oldugunu dogrular
    And response body'deki "data.order" degerinin "null" oldugunu dogrular
    And response body'deki "data.created_at" degerinin 1625299801 oldugunu dogrular
    And response body'deki "data.updated_at" degerinin 1713265170 oldugunu dogrular
    And response body'deki "data.deleted_at" degerinin "null" oldugunu dogrular
    And response body'deki "data.title" degerinin "null" oldugunu dogrular
    And response body'deki "data.id" degerinin 4 oldugunu dogrular
    And response body'deki "data.ticket_id" degerinin 31 oldugunu dogrular
    And response body'deki "data.locale" degerinin "en" oldugunu dogrular
    And response body'deki "data.title" degerinin "First Price Plan" oldugunu dogrular






  @US011_TC003
  Scenario:Geçersiz yetkilendirme ile kuponları getir
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/pricePlans" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.







