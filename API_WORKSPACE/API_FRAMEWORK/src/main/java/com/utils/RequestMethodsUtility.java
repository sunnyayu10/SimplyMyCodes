package com.utils;
import static io.restassured.RestAssured.*;

import io.restassured.response.Response;

public class RequestMethodsUtility {

	public static Response postRequestMethod(String basePath, Object body) {
		return given()
				.spec(SpecFactory.getRequestSpec())
				.body(body)
				.when()
				.post(basePath)
				.then()
				.spec(SpecFactory.getResponseSpec())
				.extract()
				.response();
		
			}
	
	public static Response getRequestMethod(String queryParam) {
		return given()
				.spec(SpecFactory.getRequestSpec())
				.when()
				.get(queryParam)
				.then()
				.spec(SpecFactory.getResponseSpec())
				.extract()
				.response();
	}
	
}
