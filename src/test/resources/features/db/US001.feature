Feature: Veritabanı

  Background: Veritabanı bağlantısı
    * Veritabanı bağlantısı kuruldu


  @DB_US01  # users tablosunda email=oske.work@gmail.com olan kullanıcının toplam toplantı süresini dakika cinsinden hesapla

   Scenario: Kullanıcının toplam toplantı süresini dakika cinsinden hesapla

    When Kullanıcı için "email" sütunundaki veriyi "users" tablosunda toplam toplantı süresi (dakika) olarak hesapla
    Then Bilgilerin başarıyla alındığını doğrula
    Then Veritabanı bağlantısını kapat

