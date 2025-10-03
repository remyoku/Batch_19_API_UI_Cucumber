package com.eurotech.bodies;

import java.util.HashMap;
import java.util.Map;

public class DataForApi {
/*
    Register New User with Name, Email, Password etc.
    {
  "name": "aFm",
  "email": "dev@eurotechstudy.com",
  "password": "123467",
  "about": "About Me",
  "terms": "10"
    }
*/

    public static Map<String,Object> registerUserBody(String name,String email,String password,String about,String terms){
        Map<String,Object> bodyMap = new HashMap<>();
        bodyMap.put("name",name);
        bodyMap.put("email",email);
        bodyMap.put("password",password);
        bodyMap.put("about",about);
        bodyMap.put("terms",terms);

        return bodyMap;
    }
/* add experience body
    {
  "job": "Junior Developer",
  "company": "EuroTech Study",
  "location": "USA",
  "fromdate": "YYYY-MM-DD",
  "todate": "YYYY-MM-DD",
  "current": "false",
  "description": "Description"
}
*/

    public static String addExperienceBody (String job, String company, String location, String fromdate, String todate, String current, String description){
        String body = """
                {
                  "job": "%s",
                  "company": "%s",
                  "location": "%s",
                  "fromdate": "%s",
                  "todate": "%s",
                  "current": "%s",
                  "description": "%s"
                }
                """.formatted(job,company,location,fromdate,todate,current,description);
        return body;
    }
}
