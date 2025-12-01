package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {

    WebDriver driver;

    public homePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ============ ELEMENTOS ============

    @FindBy(xpath = "//a[@title='Acceda a su cuenta de cliente']")
    public WebElement btnIniciarSesion;

    @FindBy(xpath = "//a[contains(@href, '/registro')]")
    public WebElement linkCrearCuenta;

    @FindBy(id = "field-id_gender-1")
    public WebElement radioSr;

    @FindBy(id = "field-firstname")
    public WebElement txtFirstName;

    @FindBy(id = "field-lastname")
    public WebElement txtLastName;

    @FindBy(id = "field-email")
    public WebElement txtEmail;

    @FindBy(id = "field-password")
    public WebElement txtPassword;

    @FindBy(id = "field-birthday")
    public WebElement txtBirthday;

    @FindBy(name = "psgdpr")
    public WebElement chkTerminos;

    @FindBy(name = "customer_privacy")
    public WebElement chkPrivacidad;

    @FindBy(xpath = "//button[@data-link-action='save-customer']")
    public WebElement btnGuardar;

    @FindBy(xpath = "//a[contains(@href,'/mi-cuenta')]")
    public WebElement txtUsuarioLogeado;

    // ============ MÉTODOS ============

    public void abrirPagina(String url) {
        driver.get(url);
    }

    public void clickIniciarSesion() {
        btnIniciarSesion.click();
    }

    public void clickCrearCuenta() {
        linkCrearCuenta.click();
    }

    public void llenarFormularioRegistro(String nombre, String apellido, String email, String password) {
        radioSr.click();
        txtFirstName.sendKeys(nombre);
        txtLastName.sendKeys(apellido);
        txtEmail.sendKeys(email);
        txtPassword.sendKeys(password);
        txtBirthday.sendKeys("15/05/1990");

        if (!chkTerminos.isSelected()) {
            chkTerminos.click();
        }
        if (!chkPrivacidad.isSelected()) {
            chkPrivacidad.click();
        }
    }

    public void clickGuardar() {
        btnGuardar.click();
    }

    public boolean esUsuarioVisible() {
        try {
            return txtUsuarioLogeado.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String obtenerNombreUsuario() {
        return txtUsuarioLogeado.getText();
    }
}
