package com.kce.service;
import java.util.ArrayList;
import java.util.List;
import com.kce.Taxi.bean.Booking;
import com.kce.Taxi.bean.Taxi;
public class TaxiService {
	  List<Taxi> taxiList = new ArrayList<>();
	    List<Booking> bookingList = new ArrayList<>();
	    int bookingId = 1;
	    public TaxiService(int count) {
	        for(int i = 1; i <= count; i++) {
	            taxiList.add(new Taxi(i));
	        }
	    }
	    public void bookTaxi(int customerId, char from, char to, int pickupTime) {
	        Taxi selectedTaxi = null;
	        int minDistance = 1000;
	        for(Taxi t : taxiList) {
	            if(t.getFreeTime() <= pickupTime) {
	                int distance = Math.abs(t.getCurrentLocation() - from);
	                if(distance == 0) {
	                    if(selectedTaxi == null ||
	                       t.getTotalEarnings() < selectedTaxi.getTotalEarnings()) {
	                        selectedTaxi = t;
	                    }
	                }
	                else {
	                    if(selectedTaxi == null && distance < minDistance) {
	                        minDistance = distance;
	                        selectedTaxi = t;
	                    }
	                    else if(selectedTaxi != null &&
	                            distance == minDistance &&
	                            t.getTotalEarnings() < selectedTaxi.getTotalEarnings()) {
	                        selectedTaxi = t;
	                    }
	                }
	            }
	        }
	        if(selectedTaxi == null) {
	            System.out.println("Booking Rejected. No Taxi Available.");
	            return;
	        }
	        int totalKm = Math.abs(to - from) * 15;

	        int amount = 100;
	        if(totalKm > 5) {
	            amount = 100 + (totalKm - 5) * 10;
	        }
	        int travelTime = Math.abs(to - from);  
	        int dropTime = pickupTime + travelTime;
	        selectedTaxi.setCurrentLocation(to);
	        selectedTaxi.setFreeTime(dropTime);
	        selectedTaxi.setTotalEarnings(
	                selectedTaxi.getTotalEarnings() + amount);
	        Booking b = new Booking(
	                bookingId,
	                customerId,
	                from,
	                to,
	                pickupTime,
	                dropTime,
	                amount,
	                selectedTaxi.getTaxiId()
	        );
	        bookingList.add(b);
	        bookingId++;

	        System.out.println("Taxi can be allotted. Taxi-" +
	                selectedTaxi.getTaxiId() + " is allotted.");
	    }
	    public void displayDetails() {
	        for(Taxi t : taxiList) {
	            System.out.println("\nTaxi-" + t.getTaxiId());
	            System.out.println("Total Earnings: Rs." + t.getTotalEarnings());
	            System.out.println("BookingID CustomerID From To Pickup Drop Amount");
	            for(Booking b : bookingList) {
	                if(b.getTaxiId() == t.getTaxiId()) {
	                    b.display();
	                }
	            }
	        }
	    }
	}

