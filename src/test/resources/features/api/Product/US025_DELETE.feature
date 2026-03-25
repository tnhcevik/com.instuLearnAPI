@Product
@US025
Feature: US025 Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip product bilgilerini silebilmek istiyorum.

  @US025_TC001
  Scenario: deleteProduct endpoint'ine dogru id ile DELETE request gönderildiginde basarili silme islemi dogrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteProduct/360" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Deleted." oldugunu dogrular.



  @US025_TC002
  Scenario: deleteProduct endpoint'ine kaydi olmayan id ile DELETE request gonderildiginde hata mesajlari dogrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteProduct/2222" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "There is not product for this id." oldugunu dogrular.


  @US25_TC003
  Scenario: deleteProduct endpoint'ine id olmadan DELETE request gonderildiginde hata mesajlari dogrulanmali

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteProduct" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.


  @US025_TC004
  Scenario: deleteProduct endpoint'ine invalid token ile DELETE request gonderildiginde hata mesajlari dogrulanmali

    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deleteProduct/361" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  @US025_TC005
  Scenario: deleteProduct endpoint'inden donen Deleted Product Id bilgisinin path parametresi ile ayni oldugunun dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteProduct/362" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki Deleted Product Id bilgisinin path parametresi ile ayni oldugunu dogrular.


  @US025_TC006
  Scenario: Silinen product kaydının GET ile doğrulanması

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deleteProduct/363" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Deleted." oldugunu dogrular.
    And api kullanicisi response bodydeki "Deleted Product Id" bilgisini kaydeder.
    And api kullanicisi "api/product/{id}" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "There is not product for this id." oldugunu dogrular.

