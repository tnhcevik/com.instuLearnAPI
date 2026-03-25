@Product
@US022
Feature: US022 Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip product'in detaylı bilgilerine erisebilmeliyim.


  @US022_TC001
  Scenario: /api/product/{id} endpoint'ine gecerli authorization bilgileri ve dogru data (id) iceren bir GET request gönderildiginde dönen status code'in 200 ve response body'deki remark bilgisinin "success" oldugu dogrulanmali.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/product/304" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.



  @US022_TC002
  Scenario: Response body icindeki list datalarının (id, creator_id, type, slug, category_id, price, point, unlimited_inventory, ordering, inventory, id, product_id, locale, title, seo_description, summary, description) içerikleri doğrulanmali.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/product/304" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi product detaylarinin 304, 1914, "virtual", "Introduction-to-Yoga-A-Beginner-s-Guide-Video-Course", 2, 100, "null", 0, 1, "null", 272, 304, "en", "Introduction to Yoga: A Beginner's Guide Video Course", "Discover the transformative power of yoga and embark on a journey to wellness.", "Discover the transformative power of yoga and embark on a journey to wellness.", "Are you ready to embark on a journey to holistic wellness?" oldugunu dogrular.


  @US022_TC003
  Scenario: Kaydi olmayan id ile GET request gonderildiginde 203 dondugu dogrulanmali.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/product/2222" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "There is not product for this id." oldugunu dogrular.


  @US022_TC004
  Scenario: Id olmadan GET request gonderildiginde 203 ve No id mesaji dondugu dogrulanmali.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/product/" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.


  @US022_TC005
  Scenario: /api/product/{id} endpoint'ine gecersiz token ile GET request gonderildiginde Unauthenticated hatasi dondugu dogrulanmali
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/product/304" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

