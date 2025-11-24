package com.sgsAssessement.sgsAssessment.config;

public class HostPropertiesDetector {

    private static final String HOSTNAME = System.getenv("WEBSITE_HOSTNAME") != null ?
            System.getenv("WEBSITE_HOSTNAME") : "localhost:8082";
    private static final String SLOT_NAME = System.getenv("WEBSITE_SLOT_NAME");

    public static String getSwaggerAPIPathSelector(){
        System.out.println("HOST NAME: "+ HOSTNAME);
        System.out.println("SLOT NAME: "+ SLOT_NAME);
        System.out.println("====================================");

        if(HOSTNAME.equalsIgnoreCase("localhost:8082")) {
            return "/api/**";
        }
        else {
            return "/api/**";
        }
    }
}
