Feature:

  @US002_TC001
  Scenario: US002_TC001 - Geçerli ID ile belirli bir kuponu getir
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/course/1995" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.

  @US02_TC02
  Scenario: US02 TC02 Bilinen ID ile Course Bilgilerini dogrula
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/course/1995" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And response body'deki degerlerin asagidaki gibi oldugunu dogrular:
      | path                    | value                            |
      | data.creator_id         | 1016                             |
      | data.slug               | Become-a-Project-Manager         |
      | data.duration           | 150                              |
      | data.support            | 1                                |
      | data.timezone           | America/New_York                 |
      | data.thumbnail          | /store/1/product-management-.jpg |
      | data.image_cover        | /store/1/product-management.jpg  |
      | data.downloadable       | 1                                |
      | data.partner_instructor | 0                                |
      | data.subscribe          | 0                                |
      | data.forum              | 0                                |
      | data.created_at         | 1624867858                       |
      | data.updated_at         | 1711967895                       |


  @US02_TC03_A01
  Scenario: US02_TC03  Geçersiz ID ile Courses Bilgilerinin Status degerlerinin dogrulanması

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/course/9999" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "There is not course for this id." oldugunu dogrular.

  @US02_TC03_A02
  Scenario: US047 TC03 A02 ID Numarası olmadan Course Status degerlerinin dogrulamsı
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/course/" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

  @US02_TC04
  Scenario: US02_TC04 Geçersiz Invalid Token
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/course/1995" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.





