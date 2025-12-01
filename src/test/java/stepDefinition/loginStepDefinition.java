package stepDefinition;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.homePage;
import utility.BrowserDriver;

public class loginStepDefinition {
    WebDriver driver;
    homePage page;
    String nombre = "Juan";
    String apellido = "Pérez";
    String email = "juan.perez" + System.currentTimeMillis() + "@test.com";
    String password = "Test@1234";

    @Before
    public void setUp() {
        driver = BrowserDriver.getDriver();
        page = new homePage(driver);
    }

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        page.abrirPagina("https://qalab.bensg.com/store/pe/");
        System.out.println("✅ Navegando a la tienda...");
    }

    @When("doy click en la opción iniciar sesión")
    public void doyClickEnLaOpcionIniciarSesion() {
        page.clickIniciarSesion();
        System.out.println("✅ Click en 'Iniciar sesión'");
    }

    @When("doy click en el link text cree una cuenta aquí")
    public void doyClickEnElLinkTextCreeUnaCuentaAqui() {
        page.clickCrearCuenta();
        System.out.println("✅ Click en 'Crear cuenta'");
    }

    @When("lleno los campos del formulario para el registro")
    public void llenoLosCamposDelFormularioParaElRegistro() {
        page.llenarFormularioRegistro(nombre, apellido, email, password);
        System.out.println("✅ Formulario completado con email: " + email);
    }

    @When("doy click en el botón guardar")
    public void doyClickEnElBotonGuardar() throws InterruptedException {
        page.clickGuardar();
        Thread.sleep(3000);
        System.out.println("✅ Click en 'Guardar'");
    }

    @Then("debería visualizar mi usuario logeado en la pantalla")
    public void deberiaVisualizarMiUsuarioLogeadoEnLaPantalla() throws InterruptedException {
        Thread.sleep(3000);
        Assert.assertTrue("❌ El usuario NO está logeado", page.esUsuarioVisible());
        String nombreUsuario = page.obtenerNombreUsuario();
        System.out.println("✅ Usuario logeado: " + nombreUsuario);

        // Validar que contenga "CUENTA" (acepta "SU CUENTA", "MI CUENTA", etc.)
        Assert.assertTrue("❌ Texto de cuenta incorrecto: " + nombreUsuario,
                nombreUsuario.toUpperCase().contains("CUENTA"));
    }

    @After
    public void tearDown() {
        BrowserDriver.close();
        System.out.println("🔚 Navegador cerrado");
    }
}










