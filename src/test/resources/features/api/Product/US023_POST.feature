@Product
@US023

Feature: US023 Bir yönetici olarak API bağlantısı üzerinden yeni bir product kaydı olusturabilmek istiyorum

  @US023_TC001
  Scenario: /api/addProduct endpoint'ine gecerli authorization ve dogru datalar ile POST request gonderildiginde status code, remark ve message bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addProduct" path parametrelerini olusturur.
    And api kullanicisi addProduct icin gecerli POST body hazirlar.
    When api kullanicisi "POST" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.



  @US023_TC002
  Scenario: /api/addProduct endpoint'ine gecersiz POST body (bos) gonderildiginde status code ve message bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addProduct" path parametrelerini olusturur.
    And api kullanicisi bos bir body hazirlar.
    When api kullanicisi "POST" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 422 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "The type field is required. (and 3 more errors)" oldugunu dogrular.



  @US023_TC003
  Scenario: /api/addProduct endpoint'ine invalid token ile dogru body gonderildiginde status code ve message bilgilerinin dogrulanmasi.

    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/addProduct" path parametrelerini olusturur.
    And api kullanicisi addProduct icin gecerli POST body hazirlar.
    When api kullanicisi "POST" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.



  @US023_TC004
  Scenario: Yeni eklenen product kaydinin GET ile dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addProduct" path parametrelerini olusturur.
    And api kullanicisi addProduct icin gecerli POST body hazirlar.
    When api kullanicisi "POST" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    #And api kullanicisi response bodydeki Added Product ID'yi kaydeder.
    And api kullanicisi response bodydeki "Added Product ID" bilgisini kaydeder.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/product/{id}" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi product bilgilerinin olusturulan kayit ile uyumlu oldugunu dogrular.