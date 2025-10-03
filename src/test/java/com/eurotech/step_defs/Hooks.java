package com.eurotech.step_defs;

import com.eurotech.utilities.ConfigurationReader;
import com.eurotech.utilities.Driver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Hooks {

    @Before
    public void setUp(){
        baseURI = ConfigurationReader.get("baseURL");
    }
    @After
    public void afterMethod(){
        reset();
        Driver.closeDriver();
    }
}
