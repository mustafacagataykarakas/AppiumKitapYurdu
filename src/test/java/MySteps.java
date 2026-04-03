import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class MySteps { // Ana kutu açıldı

    @Given("Safari acilir ve kitapyurdu sitesine gidilir")
    public void safariAcilir() throws Exception {
        Start.initializeDriver(); // Bu komut Start sınıfına gidip motoru çalıştıracak
        // Start sınıfındaki driver'ı kullanıyoruz
        Start.driver.get("https://www.kitapyurdu.com");
        Thread.sleep(3000);
    }

    @And("Cerezler kabul edilir")
    public void cerezlerKabulEdilir() throws InterruptedException {
        Thread.sleep(2000);
        Start.driver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"KABUL ET VE KAPAT\"]")).click();
    }

    @When("Ara ikonuna tiklanir")
    public void araIkonunaTiklanir() throws InterruptedException {
        Thread.sleep(2000);
        Start.driver.findElement(By.xpath("//XCUIElementTypeOther[@name=\"dolaşma\"]")).click();
    }

    @And("Arama kutusuna {string} yazilir")
    public void aramaKutusunaYazilir(String kitapAdi) throws Exception {
        Thread.sleep(3000);

        // Önce kutuyu buluyoruz
        WebElement aramaKutusu = Start.driver.findElement(By.xpath("//XCUIElementTypeSearchField"));

        // 1. Tıklıyoruz (Klavye açılması için)
        aramaKutusu.click();
        Thread.sleep(1000);

        // 2. Yazıyı yazıyoruz
        aramaKutusu.sendKeys(kitapAdi);
    }

    @And("Ara butonuna tiklanir")
    public void araButonunaTiklanir() throws Exception {
        Thread.sleep(2000);
        // Klavyedeki o mavi 'Search' (Ara) butonuna basıyoruz
        Start.driver.findElement(By.xpath("//XCUIElementTypeButton[@name='Search']")).click();
    }

    @And("Listelenen ilk kitaba tiklanir")
    public void ilkKitabaTikla() throws Exception {
        Thread.sleep(3000); // Sayfanın yüklenmesi ve resimlerin gelmesi için biraz bekle

        // Senin bulduğun o özel adresi buraya yapıştırıyoruz:
        Start.driver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"Küçük Prens\"])[1]")).click();
    }

    @And("Sepete ekle butonuna tiklanir")
    public void sepeteEkle() throws Exception {
        Thread.sleep(3000); // Ürün sayfasının tam yüklenmesi için
        // Bulduğun Sepete Ekle butonuna tıklıyoruz
        Start.driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"Sepete Ekle\"]")).click();
    }

    @Then("Urunun sepete eklendigi dogrulanir")
    public void dogrula() throws Exception {
        Thread.sleep(3000); // Sepetin güncellenmesi için bekle
        // "Sepetim 1" yazısı ekranda var mı diye kontrol ediyoruz
        boolean sepetKontrol = Start.driver.findElement(By.xpath("//XCUIElementTypeLink[@name=\"Sepetim 1\"]")).isDisplayed();

        if(sepetKontrol) {
            System.out.println("TEBRİKLER! Ürün başarıyla sepete eklendi.");
        } else {
            System.out.println("HATA: Sepet güncellenmedi.");
        }


    }
}