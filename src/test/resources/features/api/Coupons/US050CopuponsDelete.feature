

Feature: Bir yönetici olarak API baglantisi üzerinden Coupon Bilgilerini Silmek istiyorum

  @US050_TC01
  Scenario: US050 TC01  Bilinen ID Numarası ile Coupon silmek isityorum
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteCoupon/318" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Deleted." oldugunu dogrular.


  @US050_TC02_A01
  Scenario: US050 TC02 A01 Hatalı ID ile Coupon silinemediğinin doğrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteCoupon/9999" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "There is not coupon for this id." oldugunu dogrular.
   # Bu test geçmiyor

  @US050_TC02_A02
  Scenario: US050 TC02 A02 ID Olmadan Coupon silinemediğinin doğrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteCoupon/" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

  @US050_TC03
  Scenario: US050 TC03 Invalid Token ile Coupon silmek
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteCoupon/317" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 410 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

  @US050_TC04
  Scenario: US050 TC04 Silme isleminn dogrulanması
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteCoupon/316" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "Deleted Coupon ID" bilgisinin "316" oldugunu dogrular.

 @US050_TC05
  Scenario: US050 TC05 Coupon silmenin dogrulanması
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteCoupon/319" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi donen Delete sorugusnun sonucunu kayt eder
    And api kullanicisi Coupon un silindigini dogrular









