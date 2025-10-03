package com.eurotech.requests;

import static io.restassured.RestAssured.*;

import static com.eurotech.bodies.DataForApi.*;

import com.eurotech.bodies.DataForApi;
import com.eurotech.utilities.ConfigurationReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Requests {

    public static Response response; //singleton
    public static String token;
    public static int id;
    public static String userName;
    public static String userEmail;
    public static int experience_id;
    public static String experience_job;
    public static String experience_company;

    public static Response registerNewUser(String name, String email, String password, String about, String terms) {
        response = given()
                .accept(ContentType.JSON)
                .body(registerUserBody(name, email, password, about, terms))
                .when()
                .post(ConfigurationReader.get("registerNewUserEP"));

        token = response.path("token");
        id = response.path("id");
        userName = response.path("name");
        userEmail = response.path("email");

        ConfigurationReader.set("email", userEmail);
        ConfigurationReader.set("name", userName);
        ConfigurationReader.set("password", password);

        return response;

    }

    public static Response addExperience(String job, String company, String location, String fromdate, String todate, String current, String description) {
        response = given()
                .accept(ContentType.JSON)
                .header("token", ConfigurationReader.get("token"))
                .and()
                .body(addExperienceBody(job, company, location, fromdate, todate, current, description))
                .when()
                .post(ConfigurationReader.get("addExperienceEP"));

        experience_id = response.body().path("id");
        ConfigurationReader.set("experience_id", String.valueOf(experience_id));

        return response;
    }

    public static Response getExperienceById() {
        response = given()
                .accept(ContentType.JSON)
                .header("token", ConfigurationReader.get("token"))
                .and()
                .pathParam("id", experience_id)
                .when()
                .get(ConfigurationReader.get("getExperienceByIdEP"));

         experience_job = response.path("job");
         experience_company = response.path("company");

        ConfigurationReader.set("experience_job", experience_job);
        ConfigurationReader.set("experience_company", experience_company);

        return response;
    }
}
