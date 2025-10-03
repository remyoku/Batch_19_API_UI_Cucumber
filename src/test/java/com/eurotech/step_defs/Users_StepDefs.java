package com.eurotech.step_defs;

import com.eurotech.requests.Requests;
import com.eurotech.utilities.ConfigurationReader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class Users_StepDefs {
    @When("The user creates a new user with a POST request with {string} and {string} and {string} and {string} and {string}")
    public void the_user_creates_a_new_user_with_a_post_request_with_and_and_and_and(String name, String email, String password, String about, String terms) {
        Requests.registerNewUser(name, email, password, about, terms);
        Requests.response.prettyPrint();
    }

    @Then("The user verifies that the status code is {int}")
    public void the_user_verifies_that_the_status_code_is(int statusCode) {
        int actualStatusCode = Requests.response.statusCode();
        Assert.assertEquals(statusCode, actualStatusCode);
    }

    @Then("The user verifies that the response body contains {string}")
    public void the_user_verifies_that_the_response_body_contains(String content) {
        Assert.assertTrue(Requests.response.body().asString().contains(content));
        Assert.assertTrue(Requests.response.headers().hasHeaderWithName("date")); //feature eklenebilir
    }

    @Then("The compiler gets token and user_id")
    public void the_compiler_gets_token_and_user_id() {
      ConfigurationReader.set("token",Requests.token);
      ConfigurationReader.set("id",String.valueOf(Requests.id));
    }
}
