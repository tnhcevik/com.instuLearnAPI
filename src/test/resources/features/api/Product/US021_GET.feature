@Product
@US021
Feature: US021 Bir yonetici olarak API baglantisi uzerinden products'e erisebilmek istiyorum.

  @US021_TC001
  Scenario: Gecerli authorization bilgileri ile /api/products endpoint'ine GET request gonderildiginde
  status code'un 200 ve response body'deki remark bilgisinin "success" oldugu dogrulanmali.


    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/products" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.


# ORTAK STEPSLER KULLANILABILIR
# YENIDEN STEPDEFINITIONS YAPILMAYACAK


  @US021_TC002_V1
  Scenario Outline: /api/products endpoint'ine gecerli authorization ile GET request gonderildiginde
  id(x) olaninin response body'de donen tum bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/products" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body icindeki <dataIndex> indexe sahip olanin <creator_id>, "<type>", "<slug>", <category_id>, <price>, "<point>", <unlimited_inventory>, <ordering>, "<inventory>", <id>, <product_id>, "<locale>", "<title>", "<seo_description>", "<summary>", "<description>" bilgileri icerdigini dogrular.


    Examples:
      | dataIndex | creator_id | type      | slug                                                  | category_id | price | point | unlimited_inventory | ordering | inventory | id  | product_id | locale | title                     | seo_description                                                                                               | summary                         | description                      |
      | 1         | 1914       | virtual  | Introduction-to-Yoga-A-Beginner-s-Guide-Video-Course   | 2           | 100  | null     | 0                   | 1        | null        | 272   | 304          | en     | Introduction to Yoga: A Beginner's Guide Video Course     | Discover the transformative power of yoga and embark on a journey to wellness. | Discover the transformative power of yoga and embark on a journey to wellness. | Are you ready to embark on a journey to holistic wellness? 'Introduction to Yoga: A Beginner's Guide' is designed for individuals who want to explore the ancient practice of yoga and reap its numerous benefits. In this comprehensive course, you will learn the fundamentals of yoga, including basic poses, breathing techniques, and meditation practices. Led by experienced yoga instructors, you will develop strength, flexibility, and inner peace as you progress through the course. Whether you're a complete beginner or looking to deepen your practice, this course will empower you to cultivate a healthier mind, body, and spirit. Join us and unlock the transformative power of yoga today! |




  @US021_TC002_V2
  Scenario Outline: VERSION 2: /api/products endpoint'ine gecerli authorization ile GET request gonderildiginde
  id(x) olaninin response body'de donen tum bilgilerinin dogrulanmasi.

    Given api kullanicisi "admin" token ile base url olusturur.
    And api kullanicisi "api/products" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 200 oldugunu dogrular.
    And api kullanicisi response body'deki "remark" bilgisinin "success" oldugunu dogrular.
    And api kullanicisi response body icindeki <dataIndex> indexteki product'in gerekli alanlara sahip oldugunu dogrular.

    Examples:
      | dataIndex |
      | 0         |
      | 1         |



  @US021_TC003
  Scenario: /api/products endpoint'ine gecersiz token ile GET request gonderildiginde 401 ve message bilgisinin dogrulanmasi.

    Given api kullanicisi "invalid" token ile base url olusturur.
    And api kullanicisi "api/products" path parametrelerini olusturur.
    When api kullanicisi "GET" request gonderir ve donen response'i kaydedr.
    Then api kullanicisi status code'un 401 oldugunu dogrular.
    And api kullanicisi response body'deki "message" bilgisinin "Unauthenticated." oldugunu dogrular.

