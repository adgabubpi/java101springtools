package com.ph.M3_ACTIVITY1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ProductList {

	private static Scanner searchObj;

	public static void main(String[] args) {
		System.out.println("All Products:");
		
		String [] pcParts = new String[] {"laptop","mouse","keybs","monitor","printer"};
		List <String> pcPartsList = new ArrayList<String>(Arrays.asList(pcParts));
	
		for (int i = 0; i < pcPartsList.size(); i++) {
			System.out.printf("%d. %s%n", i + 1, pcPartsList.get(i));
		}
		
		pcPartsList.add("webcam");
		pcPartsList.remove("printer");

		System.out.println("");
		System.out.println("After adding and removing products:");
		for (int i = 0; i < pcPartsList.size(); i++) {
			System.out.printf("%d. %s%n", i + 1, pcPartsList.get(i));
		}
		
		System.out.println("Enter Product Name to search: ");
		searchObj = new Scanner(System.in); 
		String searchPart = searchObj.nextLine(); 
		if (pcPartsList.contains(searchPart)) {
			System.out.println("Product found: " + searchPart);
		}
		else {
			System.out.println("Product not found.");
		}
	}
}
