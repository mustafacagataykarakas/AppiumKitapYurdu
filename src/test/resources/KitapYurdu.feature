Feature: Kitapyurdu Alisveris ve Arama Testi

  Scenario: Kullanici arama yaparak Kucuk Prens kitabini sepete ekleme

    Given Safari acilir ve kitapyurdu sitesine gidilir
    And Cerezler kabul edilir
    When Ara ikonuna tiklanir
    And Arama kutusuna 'Kucuk Prens' yazilir
    And Ara butonuna tiklanir
    And Listelenen ilk kitaba tiklanir
    And Sepete ekle butonuna tiklanir
    And Urunun sepete eklendigi dogrulanir
