@DB_demo
Feature: DB Supports Tablosu Yönetimi

  @DB06TC01
  Scenario: Admin kullanicisi supports tablosuna yeni bir kayit ekler
    Given database baglantisi kurulur
    And Admin kullanicisi "supports" tablosuna eklemek icin asagidaki verileri hazirlar
      | user_id       | 867         |
      | webinar_id    | 1995        |
      | department_id | 2           |
      | title         | video_class |
      | created_at    | 1625891678  |
      | updated_at    | 1625973708  |

    Then Admin kullanicisi hazirlanan verilerle "supports" tablosuna yeni bir kayit ekler
    And Admin kullanicisi kaydin basariyla eklendigini dogrular
    And database baglantisi kapatilir
