package com.nttdata.glue;

import com.nttdata.steps.LoginStep;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.steps.UIQuerySteps;
import net.thucydides.core.annotations.Steps;

public class LoginStepDef {

    @Steps
    LoginStep loginStep;


    @When("inicio sesion con el username {string} y la contraseña {string}")
    public void inicioSesionConElUsernameYLaContraseña(String username, String password)
    {
        // Write code here that turns the phrase above into concrete actions

    }

    @Then("el codigo de respuesta de inicio de sesion es {int}")
    public void elCodigoDeRespuestaDeInicioDeSesionEs(int arg0) {
        // Write code here that turns the phrase above into concrete actions

    }
}
