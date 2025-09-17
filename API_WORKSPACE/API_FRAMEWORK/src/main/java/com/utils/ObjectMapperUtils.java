package com.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapperUtils {

	private static final ObjectMapper objectMap = new ObjectMapper();
	
	// Method to convert a POJO to a JSON String (Serialization)
	public static String convertObjectToJson(Object object) {
		try {
			return objectMap.writeValueAsString(object);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
	
	// Method to convert JSON String to a POJO (Deserialization)
	public static <T> T convertJsonToObject(String jsonString, Class<T> clazz) {
		try {
			return objectMap.readValue(jsonString, clazz);
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
	
}
