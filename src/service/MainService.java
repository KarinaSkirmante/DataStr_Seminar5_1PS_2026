package service;

import java.util.HashMap;
import java.util.Set;

import model.City;

public class MainService {
	
	public static void main(String[] args) {
		HashMap<String, City> myHashMap = new HashMap<String, City>();
		
		myHashMap.put("Ventspils", new City("Ventspils", 55.4f, "LV-3601"));
		myHashMap.put("Tukums", new City("Tukums",13.35f,"LV-3101"));
		myHashMap.put("Rīga", new City("Rīga",307.2f, "LV-3401"));
		myHashMap.put("Talsi", new City("Talsi",7.85f, "LV-3201"));
		myHashMap.put("Saldus", new City("Saldus",10.1f,"LV-3501"));
		myHashMap.put("Liepāja", new City("Liepāja",68.02f, "LV-3001"));
		myHashMap.put("Kuldīga", new City("Kuldīga",13,"LV-3301"));
		
		Set<String> allKeys = myHashMap.keySet();
		System.out.print("Visas atslēgas:");
		for(String tempS:allKeys) {
			System.out.print(tempS + " - ");
		}
		
		System.out.println();
		
		System.out.println(myHashMap.get("Saldus"));
		System.out.println(myHashMap.get("Saldussss"));//neeksistējoša atslēga un nav datu, ko atgriezt
		
		
		myHashMap.put("Saldus", new City("Adajdhakjd", 12.32f, "LV3098"));//ja tāda atslēga eksitē, tad datus pārrakstīs pāri
		System.out.println(myHashMap.get("Saldus"));
		
		
		if(!myHashMap.containsKey("Salduss")) {
			myHashMap.put("Salduss", new City("Saldus",10.1f,"LV-3501"));
		}
		
		System.out.println(myHashMap.get("Salduss"));
		
		//Dabūt tikai vērtības
		System.out.println(myHashMap.values());
		
		//atslēgas kopā ar datiem
		System.out.println(myHashMap.entrySet());
		
		myHashMap.put(null, new City("BBBBBBBB", 12.23f, "LV0987"));//HashTable nav šis iespējams
		System.out.println(myHashMap.keySet());
	}

}
