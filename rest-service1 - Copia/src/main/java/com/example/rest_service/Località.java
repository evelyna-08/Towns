package com.example.rest_service;


import java.util.ArrayList;

public class Località {
	private String name;
	private String country;
	private ArrayList<String> aliases;
	
	public Località(String name, String country, ArrayList<String> aliases) {
		this.name = name;
		this.country = country;
		this.aliases = new ArrayList<>(aliases);;
	}
	public String getName() {
		return name;
	}
	public String getCountry() {
		return country;
	}
	public ArrayList<String> getAliases() {
		return aliases;
	}

}
