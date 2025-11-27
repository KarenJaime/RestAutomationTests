package org.rest.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

public class GetPostsSteps {

    private final Actor actor = Actor.named("Bot");

    @Given("que el actor quiere consultar los posts")
    public void preparar_actor(){
        actor.whoCan(CallAnApi.at("https://jsonplaceholder.typicode.com/")
        );
    }

    @When("el actor ejecuta la petición GET a {string}")
    public void ejecutar_peticion_get(String endpoint){

        actor.attemptsTo(
                CallGetEndpoint.from(endpoint)
        );
    }
}