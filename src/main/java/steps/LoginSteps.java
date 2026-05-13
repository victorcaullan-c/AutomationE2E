package steps;

import config.ConfigTestData;
import config.UserData;
import config.JsonConfigReader;
import drivers.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

import pages.LoginPage;


import java.util.List;
import java.util.Map;

import static org.apache.hc.core5.util.Asserts.*;

public class LoginSteps {
    private final ConfigTestData testData = JsonConfigReader.getTestData();
    private LoginPage loginPage;
    private UserData selectedUser;

    public LoginSteps() {
    }

    @Given("el usuario navega a la pagina de SauceDemo")
    public void ingresoAlaPagina() {
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open(testData.getBaseUrl());
    }

    @Given("ingresa las credenciales de usuario {string}")
    public void ingresaCredencialesDelUsuario(String username) {

        selectedUser = testData.getUsers()
                .stream()
                .filter(users -> users.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado en JSON: " + username));

        loginPage.login(selectedUser.getUsername(), selectedUser.getPassword());

    }
    @Given("ingresa usuario {string} y {string}")
    public void ingresaUsuarioAndPass(String username, String pass) {
        loginPage.login(username, pass);

    }

    @And("se valida mensaje {string}")
    public void validaMensajeLogin(String messageLogin) {
        if (loginPage.isVisibleSpanText(messageLogin) || loginPage.isVisibleMessageLogin(messageLogin)) {
            System.out.println("Se visualiza " + messageLogin);
        }else{
            System.out.println("No se visualiza " + messageLogin);
        }
    }

    @And("selecciona producto {string}")
    public void seleccionaProducto(String producto){
        //loginPage.closePopUp();
        loginPage.clickProduct(producto);

    }

    @When("agrego producto a carrito")
    public void clickAddCart(){
        loginPage.addCart();
    }

    @And("click al carrito si tiene productos")
    public void clickAlCarrito() {
        loginPage.clickEnElCarrito();
    }

    @And("click en boton {string}")
    public void clickButtonCheckout(String textButton){
        loginPage.clickButtonText(textButton);
    }

    @And("completo formulario de informacion")
    public void sendDatosFormulario(DataTable dataTable) {
        List<Map<String, String>> datos = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> fila : datos) {
            String nombre = fila.get("firstName");
            String apellido = fila.get("lastName");
            String postal = fila.get("postalCode");

            loginPage.sendFirstName(nombre);
            loginPage.sendLastName(apellido);
            loginPage.sendPostaCode(postal);
        }

    }

    @And("click en {string}")
    public void clickButtonForValue(String valueInput){
        loginPage.clickButtonValue(valueInput);
    }

    @And("click en boton finish")
    public void clickButtonFinish(){
        loginPage.clickButtonFinish();
    }

    @Then("valido mensaje {string}")
    public void messageFinishCompra(String message){
        loginPage.isVisibleMessageHDos(message);
    }





}
