package com.eurotech.step_defs;

import static com.eurotech.requests.Requests.*;

import com.eurotech.pages.DashboardPage;
import com.eurotech.pages.LoginPage;
import com.eurotech.pages.UserProfilePage;
import com.eurotech.requests.Requests;
import com.eurotech.utilities.ConfigurationReader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class Experience_StepDefs {
    LoginPage loginPage = new LoginPage();
    DashboardPage dashboardPage = new DashboardPage();
    UserProfilePage userProfilePage = new UserProfilePage();

    @When("The user creates a new experience with POST request with {string} {string} {string} {string} {string} {string} {string}")
    public void the_user_creates_a_new_experience_with_post_request_with(String job, String company, String location, String fromdate, String todate, String current, String description) {
        addExperience(job, company, location, fromdate, todate, current, description);
        response.prettyPrint();
    }

    @When("The user creates a GET a request to get added experience")
    public void the_user_creates_a_get_a_request_to_get_added_experience() {
        getExperienceById();
    }

    @Then("The user verifies that job as {string} and company as {string}")
    public void the_user_verifies_that_job_as_and_company_as(String job, String company) {
        String actualJob = experience_job;
        String actualCompany = experience_company;
        Assert.assertEquals(job, actualJob);
        Assert.assertEquals(company, actualCompany);
    }

    @When("The user is on the Profile Page")
    public void the_user_is_on_the_profile_page() {
        loginPage.setUpUI();
        dashboardPage.navigateToTabs(ConfigurationReader.get("name"), "My Profile");
    }

    @Then("The user verifies that the UI experience and API experience match by using {string}")
    public void the_user_verifies_that_the_uı_experience_and_apı_experience_match_by_using(String job) {
        String experienceJob_API = experience_job;
        String experienceJob_UI = userProfilePage.addedExperienceName(job);

        Assert.assertEquals(experienceJob_API,experienceJob_UI);
    }
}
