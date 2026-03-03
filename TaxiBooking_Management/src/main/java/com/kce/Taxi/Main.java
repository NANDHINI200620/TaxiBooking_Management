package com.kce.Taxi;
import java.util.Scanner;
import com.kce.service.TaxiService;
public class Main {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        TaxiService service = new TaxiService(4);
	        while(true) {
	            System.out.println("\n1. Book Taxi");
	            System.out.println("2. Display Taxi Details");
	            System.out.println("3. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();
	            switch(choice) {
	                case 1:
	                    System.out.print("Enter Customer ID: ");
	                    int customerId = sc.nextInt();
	                    System.out.print("Enter Pickup Point (A-F): ");
	                    char from = sc.next().toUpperCase().charAt(0);
	                    System.out.print("Enter Drop Point (A-F): ");
	                    char to = sc.next().toUpperCase().charAt(0);
	                    System.out.print("Enter Pickup Time (hour): ");
	                    int time = sc.nextInt();
	                    service.bookTaxi(customerId, from, to, time);
	                    break;
	                case 2:
	                    service.displayDetails();
	                    break;
	                case 3:
	                    System.out.println("Exiting...");
	                    sc.close();
	                    System.exit(0);
	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }
}
