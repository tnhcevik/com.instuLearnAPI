
Feature: Bir yönetici olarak API bağlantısı üzerinden yeni bir coupon kaydı olusturabilmek istiyorum

  @US03_TC01
  Scenario: US03_TC01 Geçerli Bilgilerle yeni course olusturmak
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addCourse" path parametrelerini olusturur.
    Then api kullanicisi addCourse icin request body hazırlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    Then api kullanicisi response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.


  @US03_TC02
  Scenario: US03_TC02 Aynı CourseID degeri ile yeni coupon olusturlmadıgı dogrulanır
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addCourse" path parametrelerini olusturur.
    Then api kullanıcısı daha once olusturulan codeNumber ile requestBody hazirlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  @US03_TC03
  Scenario: US03_TC03 invaliToken degeri ile yeni course olusturlmadıgı dogrulanır
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/addCourse" path parametrelerini olusturur.
    Then api kullanicisi addCoupon icin request body hazırlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.









