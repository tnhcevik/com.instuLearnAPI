@Product
@US024

Feature: US024 Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip product'in bilgilerini güncelleyebilmek istiyorum.

  @US024_TC001
  Scenario: /api/updateProduct/{id} endpoint'i ile ürün güncellendigini dogrular.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateProduct/336" path parametrelerini olusturur.
    And api kullanicisi updateProduct icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Updated." oldugunu dogrular.



  @US024_TC002
  Scenario: data icermeyen PATCH body ile updateProduct istegi gonderildiginde hata mesajlarinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateProduct/336" path parametrelerini olusturur.
    And api kullanicisi bos bir body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "There is no information to update." oldugunu dogrular.


  @US024_TC003
  Scenario: updateProduct ile kaydi olmayan id gonderildiginde hata mesajlarının dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateProduct/2222" path parametrelerini olusturur.
    And api kullanicisi updateProduct icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "There is not product for this id." oldugunu dogrular.


  @US024_TC004
  Scenario: updateProduct isleminde id belirtilmeden gonderildiginde hata mesajlarinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateProduct" path parametrelerini olusturur.
    And api kullanicisi updateProduct icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.



  @US024_TC005
  Scenario: updateProduct endpoint'ine invalid token ile istek gonderildiginde hata mesajlarinin dogrulanmasi.

    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/updateProduct/331" path parametrelerini olusturur.
    And api kullanicisi updateProduct icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  @US024_TC006
  Scenario: updateProduct endpoint'inden donen Updated Product ID bilgisinin path parametresindeki id ile ayni oldugunun dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateProduct/336" path parametrelerini olusturur.
    And api kullanicisi updateProduct icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki Updated Product ID bilgisinin path parametresi ile ayni oldugunu dogrular.



  @US024_TC007
  Scenario: updateProduct endpoint'i ile guncellenen product kaydinin GET ile dogrulanmasi

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updateProduct/336" path parametrelerini olusturur.
    And api kullanicisi updateProduct icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response bodydeki "Updated Product ID" bilgisini kaydeder.
    And api kullanicisi "api/product/{id}" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi product bilgilerinin guncellenen kayit ile uyumlu oldugunu dogrular.

