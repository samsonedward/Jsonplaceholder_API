package core;


import io.restassured.RestAssured;

public class ApiClient {

	static {
        RestAssured.baseURI = ApiConstants.BASE_URL;
    }
	
	 /*private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

	    public static String getBaseUrl() {
	        return BASE_URL;*/
	    }

