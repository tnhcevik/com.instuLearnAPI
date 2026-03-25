@wip
Feature: Product Category Silme

  Scenario: Gecerli Authorization bilgileri ve dogru id iceren bir delete request ile productcategory silme

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/deleteProductCategory/66" Path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi Response body'deki "Message" bilgisinin "Successfully Deleted." oldugunu dogrular.

  Scenario:  Gecerli Authorization bilgileri ve kaydi olamayan bir id iceren bir Delete request gönderildiginde hata bilgilerini dogrulanmasi

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/deleteProductCategory/66" Path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "data.message" bilgisinin "There is not product category for this id." oldugunu dogrular.

  Scenario:  Gecerli authorization bilgileri ile id belirtilmeden bir Delete request gönderildiginde  hata bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/deleteProductCategory" Path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.

  Scenario:  Gecersiz authorization bilgileri ile dogru Id bir Delete request gönderildiginde message bilgisinin Unauthenticated oldugunu dogrulanmasi

    Given api kullanicisi "invalid" token ile Base url olusturur.
    And api kullanicisi "api/deleteProductCategory/169" Path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 401 oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

  Scenario:deleteProductCategory endpoint'inden donen response body icindeki Deleted Product Category ID bilgisinin path parametresindeki id ile ayni oldugunun dogrulanmasi.
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/deleteProductCategory/170" Path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gönderir ve dönen Response'i kaydeder.
    And kullanici Response body deki "Deleted Product Category Id" kaydeder
    Then api kullanicisi response body'deki Deleted Product Category Id bilgisinin path parametresi ile ayni oldugunu dogrular.

  Scenario:deleteProductCategory endpoint'inden donen response body icindeki Deleted Product Category ID bilgisi ile Get request gönderilerek kaydin silindigi dogrulanir
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/deleteProductCategory/163" Path parametrelerini olusturur.
    When api kullanicisi "DELETE" request gönderir ve dönen Response'i kaydeder.
    And kullanici Response body deki "Deleted Product Category Id" kaydeder
    And api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/163" Path parametrelerini olusturur.
    And api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    And api kullanicisi Response body'deki "data.message" bilgisinin "There is not product category for this id." oldugunu dogrular.








    
    