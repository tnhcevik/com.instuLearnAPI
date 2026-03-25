Feature: Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip course price plan'in bilgilerini güncelleyebilmek istiyorum.


@US014_TC001
  Scenario: /api/updatePricePlan/{id} endpoint'i ile ürün güncellendigini dogrular.
    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan/401" path parametrelerini olusturur.
    And api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki "Message" bilgisinin "Successfully Updated." oldugunu dogrular.



@US014_TC002
  Scenario: data icermeyen PATCH body ile updatePricePlan istegi gonderildiginde hata mesajlarinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan/402" path parametrelerini olusturur.
    And api kullanicisi bos bir body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "There is no information to update." oldugunu dogrular.


  @US014_TC003
  Scenario: updatePricePlan ile kaydi olmayan id gonderildiginde hata mesajlarının dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan/9999" path parametrelerini olusturur.
    And api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "There is not ticket for this id." oldugunu dogrular.


  @US014_TC004
  Scenario: updatePricePlan isleminde id belirtilmeden gonderildiginde hata mesajlarinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan" path parametrelerini olusturur.
    And api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 203 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.



  @US014_TC005
  Scenario: updatePricePlan endpoint'ine invalid token ile istek gonderildiginde hata mesajlarinin dogrulanmasi.

    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan/400" path parametrelerini olusturur.
    And api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  @US014_TC006
  Scenario: updatePricePlan endpoint'inden donen  Updated Price Plans ID bilgisinin path parametresindeki id ile ayni oldugunun dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan/402" path parametrelerini olusturur.
    And api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body'deki Updated Price Plans ID bilgisinin path parametresi ile ayni oldugunu dogrular.



  @US014_TC007
  Scenario:  course price plan endpoint'i ile guncellenen PricePlan kaydinin GET ile dogrulanmasi

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/updatePricePlan/402" path parametrelerini olusturur.
    And api kullanicisi updatePricePlan icin gecerli PATCH body hazirlar.
    When api kullanicisi "PATCH" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response bodydeki "Updated Price Plans ID" bilgisini kaydeder.
    And api kullanicisi "/api/pricePlan/{id}" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi PricePlan bilgilerinin guncellenen kayit ile uyumlu oldugunu dogrular.