Feature:Bir yönetici olarak API baglantisi üzerinden
  belirtilen id numarasına sahip course price plan'in detaylı bilgilerine erisebilmeliyim.


  @US012_TC01
  Scenario:US012_TC01 - Geçerli ID ile belirli bir kuponu getir
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/pricePlan/31" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.

  @US012_TC02
  Scenario:Bilinen ID ile pricePlan Bilgilerini dogrula
  (id, creator_id, webinar_id, bundle_id, start_date, end_date, discount, capacity, order, created_at,
  updated_at, deleted_at, title, id, ticket_id, locale, title) içerikleri doğrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/pricePlan/31" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And response body'deki degerlerin asagidaki gibi oldugunu dogrular:
      | path            | value            |
      | data.creator_id | 864              |
      | data.webinar_id | 2003             |
      | data.bundle_id  | null             |
      | data.start_date | 1719792000       |
      | data.end_date   | 1722384000       |
      | data.discount   | 25               |
      | data.count      | 20               |
      | data.capacity   | 55               |
      | data.order      | null             |
      | data.created_at | 1625299801       |
      | data.deleted_at | null             |
      | data.title      | null             |
      | data.id         | 4                |
      | data.ticket_id  | 31               |
      | data.locale     | en               |
      | data.title      | First Price Plan |


  @US012_TC03
  Scenario:Geçersiz ID ile pricePlan Bilgilerinin Status degerlerinin dogrulanması

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/pricePlan/676767" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "There is not ticket for this id." oldugunu dogrular.

  @US012_TC03
  Scenario:ID Numarası olmadan pricePlan Status degerlerinin dogrulamsı
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/pricePlan/" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

  @US012_TC04
  Scenario:Geçersiz Invalid Token
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/pricePlan/31" path parametrelerini olusturur.
    Then api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "Unauthenticated" oldugunu dogrular.