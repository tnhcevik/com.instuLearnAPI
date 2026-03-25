
Feature: Product Categories API

  #US:Bir yönetici olarak API bağlantısı üzerinden product categories’e erişebilmek istiyorum.

  Scenario: Gecerli Authorization ile Product Categories cagrisi
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategories" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "success" oldugunu dogrular.


  Scenario: id(x) olaninin response body'de dönen bilgilerinin dogrulanmasi
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategories" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then  api kullanicisi response body de 1. indexe sahip olanin parent_id,order,title,id,product_category_id,locale bilgileri icerdigi dogrular.

  Scenario: api/productsCategories endpointine gecersiz token ile GET request gonderildiginde 401 ve message     bilgisinin Unauthenticated dogrulanmasi
    Given  api kullanicisi "invalid" token ile Base url olusturur.
    And api kullanicisi "api/productCategories" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 401 oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.








