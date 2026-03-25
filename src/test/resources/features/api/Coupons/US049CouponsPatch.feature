

Feature: Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip coupon'un bilgilerini güncelleyebilmek istiyorum.
# Guncelleme yapmadan once dogru ID numarası almalsının


  @US049_TC01
  Scenario: US049 TC01 Gecerli Bilgilerle PATCH Sorgusu Oncesinde CouponID si al
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateCoupon/321" path parametrelerini olusturur.
    And api kullanicisi updateCoupon  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.


  @US049_TC02
   Scenario: US049 TC02 Bos bilgilerle Guncelleme yapılamadıgının dogrulanması
     Given api kullanicisi "admin" token ile base url olusturur.
     And api kullanicisi "api/updateCoupon/321" path parametrelerini olusturur.
     Then api kullanicisi bos response body hazirlar
     Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
     Then api kullanicisi status code'un 203 oldugunu dogrular.
     And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
     Then api kullanicisi response body'deki "message" bilgisinin "There is no information to update." oldugunu dogrular.


  @US049_TC03_A01
   Scenario: US049 TC03 A01 Gecersiz ID numarası ile gunceleme yapılmadadığının dogrulanması
     Given api kullanicisi "admin" token ile base url olusturur.
     And api kullanicisi "api/updateCoupon/9999" path parametrelerini olusturur.
     # Testten once mutlaka gecersiz bir ID numarsı girmelisn [9999]
     And api kullanicisi updateCoupon  icin request body hazırlar
     Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
     Then api kullanicisi status code'un 203 oldugunu dogrular.
     And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
     And api kullanicisi response body'deki "message" bilgisinin "There is no information to update." oldugunu dogrular.

  @US049_TC03_A02
    Scenario: US049 TC03 A02 Numarası olmadan Patch Sorgusunda Guncelleme Olamdıgının dogrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateCoupon/" path parametrelerini olusturur.
    And api kullanicisi updateCoupon  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

  @US049_TC04
    Scenario: US049 TC04 Gecersiz token Numarası ile guncelleme yapılamadıgının dogrulanamsı
      Given api kullanicisi "invalid" token ile base url olusturur.
      And api kullanicisi "api/updateCoupon/321" path parametrelerini olusturur.
      # burada gecerli bir CouponID si girmek zorundasın
      And api kullanicisi updateCoupon  icin request body hazırlar
      Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
      Then api kullanicisi status code'un 401 oldugunu dogrular.
      And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

  @US049_TC05
    Scenario: US049 TC05 Guncellenen CouponID sinini dogrulanması
      Given api kullanicisi "admin" token ile base url olusturur.
      And api kullanicisi "api/updateCoupon/318" path parametrelerini olusturur.
      And api kullanicisi updateCoupon  icin request body hazırlar
      Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
      Then api kullanicisi status code'un 200 oldugunu dogrular.
      And api kullanicisi response body'deki "Updated Coupon ID" bilgisinin 318 oldugunu dogrular.
      Then api kullanicisi path param id ile response id'nin eşleştiğini doğrular

    @US049_TC06
    Scenario: US049 TC06 Patch den donen CouponId nin Get den donen Coupon Id ile aynı oldugunu dogrulamak
      # BU STEP OLMADI. TEK PART YAPMAK DAHA İYİ OLACAK SANIRIM
      Given api kullanicisi "admin" token ile base url olusturur.
      And api kullanicisi "api/updateCoupon/318" path parametrelerini olusturur.
      And api kullanicisi updateCoupon  icin request body hazırlar
      Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
      Then api kullanicisi status code'un 200 oldugunu dogrular.
      And api kullanicisi Patch den donen "Updated Coupon ID" yi kayt eder
      Then api kullanicisi guncellenen Coupon bilgilerini kayt eder
      And api kullanicisi Coupon bilgilerinin guncellendigini dogrular







