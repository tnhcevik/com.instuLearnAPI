
Feature: Product Category Detaylarının Getirilmesi
  #Bir yönetici olarak Api baglantisi üzerinden belirtilen id numarasına sahip product category'nin detay bilgilerine erişebilmek istiyorum

  Scenario: Gecerli token ve gecerli id ile product category detaylarının basarılı sekilde getirilmesi

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/66" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 200 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "success" oldugunu dogrular.

  Scenario: Gecerli token ve var olmayan id istegi gönderilmesi sonucunda hata dönmeli

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/215" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.

  Scenario: "api/productCategory/66 icin response body icindeki list datalarinin(id,parent_id,icon,order,title,id,product_category_id,locale,title) iceriklerinin dogrulanmasi

    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/66" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then dönen response body icindeki list datalarinin icerikleri dogrulanir

  Scenario: Kaydi olmayan id ile GET request gonderildiginde 203 dondugu dogrulanmali.
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/215" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "data.message" bilgisinin "There is not product category for this id." oldugunu dogrular.

  Scenario: Id olmadan GET request gonderildiginde 203 ve No id mesaji dondugu dogrulanmali.
    Given api kullanicisi "admin" token ile Base url olusturur.
    And api kullanicisi "api/productCategory" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 203 oldugunu dogrular.
    And api kullanicisi Response body'deki "remark" bilgisinin "failed" oldugunu dogrular.
    And api kullanicisi Response body'deki "data.message" bilgisinin "No id" oldugunu dogrular.

  Scenario: /api/productCategory/{id} endpoint'ine gecersiz token ile GET request gonderildiginde Unauthenticated hatasi dondugu dogrulanmali

    Given api kullanicisi "invalid" token ile Base url olusturur.
    And api kullanicisi "api/productCategory/66" Path parametrelerini olusturur.
    When api kullanicisi "GET" request gönderir ve dönen Response'i kaydeder.
    Then api kullanicisi Status code'un 401 oldugunu dogrular.
    And api kullanicisi Response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.




