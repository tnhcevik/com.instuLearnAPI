@DB_demo
@DB
Feature: Become Instructors Rollere göre kisi sayilarinin listelenmesi
  #US:
  Background:
    Given Database baglantisi olusturulur

  Scenario Outline: rollere göre kisi sayılarının dogrulanması

    When kullanici rollere göre kisi sayılarını sorgular
    Then role "<role>" sahip kisi sayısının <expected_count> oldugu dogrulanır
    And Database bağlantısı kapatılır
    Examples:
      | role         | expected_count |
      | teacher      | 1             |
      | organization | 1              |

