Feature: Bir yönetici olarak API bağlantısı üzerinden coupons'a erişebilmek istiyorum.

  @US001_TC001
  Scenario: US001_TC001 GET SORGUSU Courses
  /api/coupons endpoint'ine gecerli authorization bilgileri ile
  bir GET request gönderildiginde dönen status code'in 200
  ve response body'deki remark bilgisinin "success" oldugu dogrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/courses" path parametrelerini olusturur.
    When api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.

  @US001_TC002
  Scenario: US046 TC02 GET SORGUSU BELIRLI ID

    Given Api kullanicisi baseUrl olusturur
    When Api kullanicisi Id'si 1995 olan coupon icin bir get sorgusu yapar
    And response body'deki "data.teacher_id" degerinin 1016 oldugunu dogrular
    And response body'deki "data.creator_id" degerinin 1016 oldugunu dogrular
    And response body'deki "data.category_id" degerinin "611" oldugunu dogrular
    And response body'deki "data.type" degerinin "course" oldugunu dogrular


  @US001_TC003
  Scenario: US046 TC03 - Geçersiz yetkilendirme ile kuponları getir
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/courses" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.









