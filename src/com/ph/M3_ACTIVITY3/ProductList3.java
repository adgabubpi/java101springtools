package com.ph.M3_ACTIVITY3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ProductList3 {

	private static Scanner searchObj;

	public static void main(String[] args) {
		String [] pcParts = new String[] {"laptop,200000","mouse,3000","keybs,5000","monitor,15000","printer,10000"};
		//List <String> pcPartsList = new ArrayList<String>(Arrays.asList(pcParts));
		
        List<List<String>> pcPartsList = new ArrayList<>();
        for (String part : pcParts) {
            String[] split = part.split(",", 2); 
            List<String> pair = new ArrayList<>();
            pair.add(split[0]); 
            pair.add(split[1]); 
            pcPartsList.add(pair);
        }

		boolean exitCtr = false;
		Boolean partFound = false;
		do {
			System.out.println("Select an option :");
			System.out.println("1. Search a product");
			System.out.println("2. Add a product");
			System.out.println("3. Print all products and prices");
			System.out.println("4. Find the cheapest product");
			System.out.println("5. Exit");
			
			searchObj = new Scanner(System.in); 
			Integer menuSelect = searchObj.nextInt(); 
			switch (menuSelect.intValue()) {
			case 1:
				System.out.println("Enter product name to search: ");
				searchObj = new Scanner(System.in); 
				String searchPart = searchObj.nextLine(); 
				partFound = false;
		        for (List<String> item : pcPartsList) {
			            if (item.get(0).equalsIgnoreCase(searchPart)) {
							System.out.println("Product found: " + searchPart);
							partFound = true;
			                break;
			            }
			        }
				if (partFound == false ) {
					System.out.println("Product not found!");
				}
			break;
			case 2:
				System.out.println("Enter product name to add: ");
				searchObj = new Scanner(System.in); 
		
				String addPart = searchObj.nextLine(); 
				partFound = false;
		        for (List<String> item : pcPartsList) {
			            if (item.get(0).equalsIgnoreCase(addPart)) {
							System.out.println("Product already exist: " + addPart);
							partFound = true;
			                break;
			            }
			        }
				if (partFound == false ) {
					System.out.println("Enter price: ");
					String addPrice = searchObj.nextLine(); 
			        List<String> newPart = new ArrayList<>();
			        newPart.add(addPart);
			        newPart.add(addPrice);
			        pcPartsList.add(newPart);
					System.out.println("Product added!");
				}
			break;
			case 3:
				System.out.println("All products and prices: ");
		        for (List<String> item : pcPartsList) {
		            System.out.println(item.get(0) + " - " + item.get(1));
		        }
				System.out.println("Total products: " + pcPartsList.size());
			break;
			case 4:
				for (int i = 0; i < pcPartsList.size() - 1; i++) {
				    for (int j = 0; j < pcPartsList.size() - 1 - i; j++) {
				        int priceA = Integer.parseInt(pcPartsList.get(j).get(1));
				        int priceB = Integer.parseInt(pcPartsList.get(j + 1).get(1));
				        if (priceA > priceB) {
				            List<String> temp = pcPartsList.get(j);
				            pcPartsList.set(j, pcPartsList.get(j + 1));
				            pcPartsList.set(j + 1, temp);
				        }
				    }
				}
				System.out.println("Cheapest product: " + pcPartsList.get(0).get(0) + " - " + pcPartsList.get(0).get(1));
			break;
			case 5:
				System.out.println("Bye...");
				exitCtr = true;
			break;
			default:
			}
			System.out.println("");
		} while (exitCtr == false);
	}
}
