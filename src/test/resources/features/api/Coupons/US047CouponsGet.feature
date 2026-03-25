Feature:

  @US047_TC01
  Scenario: US047 TC01 - Geçerli ID ile belirli bir kuponu getir
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/coupon/7" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.

@US047_TC02
  Scenario: US047 TC02 Bilinen ID ile Coupon Bilgilerini dogrula
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/coupon/7" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And response body'deki degerlerin asagidaki gibi oldugunu dogrular:
      | path                    | value        |
      | data.creator_id         | 1            |
      | data.title              | Black Friday |
      | data.discount_type      | percentage   |
      | data.source             | course       |
      | data.code               | BLK2021      |
      | data.amount             | 10           |
      | data.count              | 20           |
      | data.user_type          | all_users    |
      | data.product_type       | all          |
      | data.for_first_purchase | 0            |
      | data.status             | active       |
      | data.expired_at         | 1797193740   |
      | data.created_at         | 1626132792   |


  @US047_TC03_A01
Scenario: US047 TC03 A01  Geçersiz ID ile Coupon Bilgilerinin Status degerlerinin dogrulanması

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/coupon/9999" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "There is not coupon for this id." oldugunu dogrular.

  @US047_TC03_A02
Scenario: US047 TC03 A02 ID Numarası olmadan Coupon Status degerlerinin dogrulamsı
  Given api kullanicisi "admin" token ile base url olusturur.
  And api kullanicisi "api/coupon/" path parametrelerini olusturur.
  Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
  Then api kullanicisi status code'un 203 oldugunu dogrular.
  And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
  Then api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

@US048_TC04
Scenario: US048 TC04 Geçersiz Invalid Token
  Given api kullanicisi "invalid" token ile base url olusturur.
  And api kullanicisi "api/coupon/7" path parametrelerini olusturur.
  Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
  Then api kullanicisi status code'un 401 oldugunu dogrular.
  Then api kullanicisi response body'deki "message" bilgisinin "Unauthenticated" oldugunu dogrular.





