

Feature: Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip coupon'un bilgilerini güncelleyebilmek istiyorum.



  @US04_TC01
  Scenario: US04_TC01 Gecerli Bilgilerle PATCH Sorgusu Oncesinde CourseID si al
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateCourse/1995" path parametrelerini olusturur.
    And api kullanicisi updateCourse  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.


  @US04_TC02
  Scenario: US04_TC02Bos bilgilerle Guncelleme yapılamadıgının dogrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateCourse/1995" path parametrelerini olusturur.
    Then api kullanicisi bos response body hazirlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    Then api kullanicisi response body'deki "message" bilgisinin "There is no information to update." oldugunu dogrular.


  @US04_TC03_A01
  Scenario: US04_TC03 A01 Gecersiz ID numarası ile gunceleme yapılmadadığının dogrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatecourse/9999" path parametrelerini olusturur.
     # Testten once mutlaka gecersiz bir ID numarsı girmelisn [9999]
    And api kullanicisi updateCourse  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

  @US04_TC03_A02
  Scenario: US04_TC04_A02Numarası olmadan Patch Sorgusunda Guncelleme Olamdıgının dogrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatecourse/" path parametrelerini olusturur.
    And api kullanicisi updateCourse  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

  @US04_TC04
  Scenario: US04_TC05 Gecersiz token Numarası ile guncelleme yapılamadıgının dogrulanamsı
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/updateCourse/1995" path parametrelerini olusturur.
      # burada gecerli bir CouponID si girmek zorundasın
    And api kullanicisi updateCourse  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.


  @US04_TC05
  Scenario: US04_TC06 Guncellenen Course ID sinini dogrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateCourse/1995" path parametrelerini olusturur.
    And api kullanicisi updateCourse  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "Updated Course ID" bilgisinin 1995 oldugunu dogrular.


  @US04_TC06
  Scenario: US04_TC06 Patch den donen CouponId nin Get den donen Coupon Id ile aynı oldugunu dogrulamak
      # BU STEP OLMADI. TEK PART YAPMAK DAHA İYİ OLACAK SANIRIM
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateCourse/1995" path parametrelerini olusturur.
    And api kullanicisi updateCourse  icin request body hazırlar
    Then api kullanicisi "PATCH" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi Patch den donen "Updated Course ID" yi kayt eder
    Then api kullanicisi guncellenen Coupon bilgilerini kayt eder
    And api kullanicisi Coupon bilgilerinin guncellendigini dogrular







