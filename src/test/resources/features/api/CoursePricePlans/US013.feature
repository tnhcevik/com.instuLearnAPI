Feature: Bir yönetici olarak API bağlantısı üzerinden yeni bir course price plan kaydı olusturabilmek istiyorum.

  @US013_TC01
  Scenario: TC01 Geçerli Bilgilerle yeni coupon olusturmak
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addPricePlan" path parametrelerini olusturur.
    Then api kullanicisi addPricePlan icin post body hazirlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    Then api kullanicisi response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.


  @US13_TC02
  Scenario: TC02 Aynı CouponID degeri ile yeni coupon olusturlmadıgı dogrulanır
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addPricePlan" path parametrelerini olusturur.
    Then api kullanıcısı daha once olusturulan codeNumber ile requestBody hazirlar
    Then api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 422 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "The title field is required. (and 3 more errors)" oldugunu dogrular.


  @US13_TC03
  Scenario: TC03 invaliToken degeri ile yeni coupon olusturlmadıgı dogrulanır
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/addPricePlan" path parametrelerini olusturur.
    Then api kullanicisi addPricePlan icin post body hazirlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  @US13_TC04
  Scenario: Yeni eklenen product kaydinin GET ile dogrulanmasi.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addPricePlan" path parametrelerini olusturur.
    Then api kullanicisi addPricePlan icin post body hazirlar
    When api kullanicisi POST request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response bodydeki  pricePlan ID'yi kaydeder.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/pricePlan/{id}" path parametrelerini olusturur.
    When api kullanicisi GET request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi pricePlan bilgilerinin olusturulan kayit ile uyumlu oldugunu dogrular.