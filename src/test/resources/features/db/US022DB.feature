@DB_demo
@DB22
Feature:

  @DB22TC01preConditionx
  Scenario: Tablonun sutun isimlerini ve ilk satirdaki icerikleri eslestirerek yazdir
    Given database baglantisi kurulur
    Then Admin kullanicisi "products" tablosundaki sutun isimlerini ve ilk satirdaki icerikleri eslestirerek consola yazdirir
    And database baglantisi kapatilir

  @DB22TC02
  Scenario: Belirli Onayları Almış Kullanıcıları Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi "users" tablosundan "financial_approval" almıs ve "installment_approval" almıs ve "enable_registration_bonus" almıs kullaniclarin listesini konsola yazdirir
    And database baglantisi kapatilir
    
    
  @DB022TC03  
  Scenario: Kullanıcıları Onay Durumlarına Göre Gruplayarak Bonus İstatistiklerini Listeleme
    Given database baglantisi kurulur
    Then Admin kullanicisi "users" tablosunu onay durumlarina gore gruplandirir ve her gruptaki ortalama bonus miktari ile kullanici sayisini listeler
    And database baglantisi kapatilir
