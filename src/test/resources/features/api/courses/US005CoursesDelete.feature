

Feature: Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip course bilgilerini silebilmek istiyorum.

  @US05_TC01
  Scenario: US05_TC01  Bilinen ID Numarası ile Course silmek isityorum
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteCourse/1995" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Deleted." oldugunu dogrular.


  @US05_TC02_A01
  Scenario: US05_TC02_A01 A01 Hatalı ID ile Course silinemediğinin doğrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteCourse/9999" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "There is not coupon for this id." oldugunu dogrular.
   # Bu test geçmiyor

  @US05_TC02_A02
  Scenario: US05_TC02_A02 ID Olmadan Course silinemediğinin doğrulanması
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteCourse/" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "No id" oldugunu dogrular.

  @US05_TC03
  Scenario: US05_TC03 Invalid Token ile Course silmek
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteCourse/1995" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 410 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

  @US05_TC04
  Scenario: @US05_TC04 Silme isleminn dogrulanması
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteCourse/1995" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "Deleted Course ID" bilgisinin "1995" oldugunu dogrular.

  @US05_TC05
  Scenario: US05_TC05 Course silmenin dogrulanması
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteCourse/1995" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi donen Delete sorugusnun sonucunu kayt eder










