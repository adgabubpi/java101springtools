package com.ph.M3_ACTIVITY2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ProductList2 {

	private static Scanner searchObj;

	public static void main(String[] args) {
		String [] pcParts = new String[] {"laptop","mouse","keybs","monitor","printer"};
		List <String> pcPartsList = new ArrayList<String>(Arrays.asList(pcParts));
	
		boolean exitCtr = false;
		do {
			System.out.println("Select an option :");
			System.out.println("1. Search a product");
			System.out.println("2. Add a product");
			System.out.println("3. Print all products and count");
			System.out.println("4. Exit");
			
			searchObj = new Scanner(System.in); 
			Integer menuSelect = searchObj.nextInt(); 
			switch (menuSelect.intValue()) {
			case 1:
				System.out.println("Enter product name to search: ");
				searchObj = new Scanner(System.in); 
				String searchPart = searchObj.nextLine(); 
				if (pcPartsList.contains(searchPart)) {
					System.out.println("Product found: " + searchPart);
				}
				else {
					System.out.println("Product not found!");
				}
			break;
			case 2:
				System.out.println("Enter product name to add: ");
				searchObj = new Scanner(System.in); 
				String addPart = searchObj.nextLine(); 
				if (!pcPartsList.contains(addPart)) {
					pcPartsList.add(addPart);
					System.out.println("Product added!");
				}
				else {
					System.out.println("Product already exist!");
				}
			break;
			case 3:
				System.out.println("All products: ");
				for (int i = 0; i < pcPartsList.size(); i++) {
					System.out.printf("%d. %s%n", i + 1, pcPartsList.get(i));
				}
				System.out.println("Total unique products: " + pcPartsList.size());
			break;
			case 4:
				System.out.println("Bye...");
				exitCtr = true;
			break;
			default:
			}
			System.out.println("");
		} while (exitCtr == false);
	}
}
