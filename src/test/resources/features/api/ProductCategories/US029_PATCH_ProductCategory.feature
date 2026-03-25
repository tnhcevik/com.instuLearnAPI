
Feature:  Product Category Güncelleme
  # US_029 Bir yönetici olarak API baglantisi üzerinden belirtilen id numarasına sahip productcategory'in bilgilerini güncelleyebilmek istiyorum.

  Scenario:Gecerli Id ve gecerli data ile product category güncelleme
    Given api kullanicisi "admin" token ile Base url olusturur.
    When api kullanicisi "api/updateProductCategory/66" Path parametrelerini olusturur.
    And kullanici Patch request icin body olusturur
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi Response body'deki "Message" bilgisinin "Successfully Updated." oldugunu dogrular.


  Scenario: api/addProductCategory endpoint'ine data icermeyen bir PATCH request gonderildiginde status code ve message bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/updateProductCategory/66" Path parametrelerini olusturur.
    And api kullanicisi addProductCategory icin data icermeyen body hazirlar.
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "There is no information to update." oldugunu dogrular.

  Scenario: Gecerli authorization bilgileri ile kaydi olmayan bir id ve dogru data iceren bir body gonderildiginde hata bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/updateProductCategory/250" Path parametrelerini olusturur.
    And kullanici Patch request icin body olusturur
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "data.message" bilgisinin "There is not product category for this id." oldugunu dogrular.

  Scenario: Gecerli authorization bilgileri ile id belirtilmeden ve dogru data iceren bir body gonderildiginde hata bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/updateProductCategory" Path parametrelerini olusturur.
    And kullanici Patch request icin body olusturur
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.

  Scenario: Gecersiz authorization bilgileri ile gecerli Id ve gecerli data ile product category güncelleyemediginin dogrulanmasi
    Given api kullanicisi "invalid" token ile Base url olusturur.
    When api kullanicisi "api/updateProductCategory/66" Path parametrelerini olusturur.
    And kullanici Patch request icin body olusturur
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 401 oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.


  Scenario: updateProductCategory endpoint'inden donen Updated Category ID bilgisinin path parametresindeki id ile ayni oldugunun dogrulanmasi.
    Given api kullanicisi "admin" token ile Base url olusturur.
    When api kullanicisi "api/updateProductCategory/66" Path parametrelerini olusturur.
    And kullanici Patch request icin body olusturur
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    And api kullanicisi response body'deki Updated ProductCategory ID bilgisinin path parametresi ile ayni oldugunu dogrular.


  Scenario: guncellenen product kaydinin GET ile dogrulanmasi
    Given api kullanicisi "admin" token ile Base url olusturur.
    When api kullanicisi "api/updateProductCategory/66" Path parametrelerini olusturur.
    And kullanici Patch request icin body olusturur
    When api kullanicisi "PATCH" request gönderir ve dönen Response'i kaydeder.
    And kullanici Response body deki "Updated Category Id" kaydeder
    And api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/{id}" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "data.translations[0].title" bilgisinin "Education" oldugunu dogrular.








