
Feature:Yeni bir Product Category olusturma
  #Bir yönetici olarak API baglantisi üzerinden yeni bir product category kaydi olusturabilmek istiyorum

  Scenario: Gecerli Authorization bilgileri ve dogru data(title) ile POST request gonderildiginde status code, remark ve message bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/addProductCategory" Path parametrelerini olusturur.
    And api kullanicisi addProductCategory icin gecerli POST body hazirlar.
    When api kullanicisi "POST" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi Response body'deki "Message" bilgisinin "Successfully Added." oldugunu dogrular.


  Scenario: /api/addProductCategory endpoint'ine data icermeyen bir  POST request gonderildiginde status code ve message bilgilerinin dogrulanmasi.


    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/addProductCategory" Path parametrelerini olusturur.
    And api kullanicisi addProductCategory icin data icermeyen body hazirlar.
    When api kullanicisi "POST" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 422 oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "The title field is required." oldugunu dogrular.

  Scenario: Gecersiz Authorization bilgileri ve dogru data(title) ile POST request gonderildiginde status code, remark ve message bilgilerinin dogrulanmasi.

    Given api kullanicisi "invalid" token ile Base url olusturur.
    And api kullanicisi "api/addProductCategory" Path parametrelerini olusturur.
    And api kullanicisi addProductCategory icin gecerli POST body hazirlar.
    When api kullanicisi "POST" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 401 oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

  Scenario: Yeni olusturulan ProductCategorinin  GET ile dogrulanmasi
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/addProductCategory" Path parametrelerini olusturur.
    And api kullanicisi addProductCategory icin gecerli POST body hazirlar.
    When api kullanicisi "POST" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And kullanici Response body deki "Added Category ID" kaydeder
    And api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/{id}" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "data.translations[0].title" bilgisinin "Educational Equipment" oldugunu dogrular.


