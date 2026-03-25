Feature: Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip course price plan bilgilerini silebilmek istiyorum.


  @US015_TC001
  Scenario: deletePricePlan endpoint'ine dogru id ile DELETE request gönderildiginde basarili silme islemi dogrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "/api/deletePricePlan/404" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Deleted." oldugunu dogrular.


  @US015_TC002
  Scenario: deletePricePlan endpoint'ine kaydi olmayan id ile DELETE request gonderildiginde hata mesajlari dogrulanmali.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deletePricePlan/4343" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "There is not ticket for this id." oldugunu dogrular.


  @US15_TC003
  Scenario: deletePricePlan endpoint'ine id olmadan DELETE request gonderildiginde hata mesajlari dogrulanmali

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deletePricePlan" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.


  @US015_TC004
  Scenario: deletePricePlan endpoint'ine invalid token ile DELETE request gonderildiginde hata mesajlari dogrulanmali

    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deletePricePlan/405" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  @US015_TC005
  Scenario: deletePricePlan endpoint'inden donen Deleted  Price Plan Id  bilgisinin path parametresi ile ayni oldugunun dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/deletePricePlan/406" path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki Deleted Price Plan Id bilgisinin path parametresi ile ayni oldugunu dogrular.


  @US015_TC006

  Scenario: Silinen course price plan kaydının GET ile doğrulanması
    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/deletePricePlan/407" path parametrelerini olusturur.
    Then api kullanicisi "DELETE" request gonderir ve donen response'i kaydeder.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi donen Delete sorugusnun sonucunu kayt eder
    And api kullanicisi Coupon un silindigini dogrular