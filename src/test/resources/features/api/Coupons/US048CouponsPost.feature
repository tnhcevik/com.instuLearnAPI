
Feature: Bir yönetici olarak API bağlantısı üzerinden yeni bir coupon kaydı olusturabilmek istiyorum

  @US048_TC01
  Scenario: US048 TC01 Geçerli Bilgilerle yeni coupon olusturmak
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addCoupon" path parametrelerini olusturur.
    Then api kullanicisi addCoupon icin request body hazırlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    Then api kullanicisi response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.
    # api kullanicisi olusturulan CouponID degerini kayt eder And kayıt başarısız

  @US048_TC02
  Scenario: US048 TC02 Aynı CouponID degeri ile yeni coupon olusturlmadıgı dogrulanır
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/addCoupon" path parametrelerini olusturur.
    Then api kullanıcısı daha once olusturulan codeNumber ile requestBody hazirlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 422 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "The code has already been taken." oldugunu dogrular.


  @US048_TC03
  Scenario: US048 TC03 invaliToken degeri ile yeni coupon olusturlmadıgı dogrulanır
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/addCoupon" path parametrelerini olusturur.
    Then api kullanicisi addCoupon icin request body hazırlar
    And api kullanicisi "POST" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.







