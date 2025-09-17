package com.utils;

import com.github.javafaker.Faker;

public class RandomDataGenerator {

	
		private static final Faker faker = new Faker();
		
	public static String getFirstname() {
		return faker.name().firstName();
	}
	
	public static String getLastname() {
		return faker.name().lastName();
		
	}
	
	public static int getTotalprice() {
		return faker.number().numberBetween(100, 1000);
	}
}
