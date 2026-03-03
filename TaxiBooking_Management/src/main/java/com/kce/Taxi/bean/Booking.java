package com.kce.Taxi.bean;

public class Booking {
	 private int bookingId;
	    private int customerId;
	    private char from;
	    private char to;
	    private int pickupTime;
	    private int dropTime;
	    private int amount;
	    private int taxiId;

	    public Booking(int bookingId, int customerId, char from, char to,
	                   int pickupTime, int dropTime, int amount, int taxiId) {
	        this.bookingId = bookingId;
	        this.customerId = customerId;
	        this.from = from;
	        this.to = to;
	        this.pickupTime = pickupTime;
	        this.dropTime = dropTime;
	        this.amount = amount;
	        this.taxiId = taxiId;
	    }

		public int getBookingId() {
			return bookingId;
		}

		public void setBookingId(int bookingId) {
			this.bookingId = bookingId;
		}

		public int getCustomerId() {
			return customerId;
		}

		public void setCustomerId(int customerId) {
			this.customerId = customerId;
		}

		public char getFrom() {
			return from;
		}

		public void setFrom(char from) {
			this.from = from;
		}

		public char getTo() {
			return to;
		}

		public void setTo(char to) {
			this.to = to;
		}

		public int getPickupTime() {
			return pickupTime;
		}

		public void setPickupTime(int pickupTime) {
			this.pickupTime = pickupTime;
		}

		public int getDropTime() {
			return dropTime;
		}

		public void setDropTime(int dropTime) {
			this.dropTime = dropTime;
		}

		public int getAmount() {
			return amount;
		}

		public void setAmount(int amount) {
			this.amount = amount;
		}
		public int getTaxiId() {
			return taxiId;
		}
		public void setTaxiId(int taxiId) {
			this.taxiId = taxiId;
		}
		public void display() {
		    System.out.println(
		        bookingId + "      " +
		        customerId + "      " +
		        from + "     " +
		        to + "     " +
		        pickupTime + "      " +
		        dropTime + "      " +
		        amount
		    );
		}
	    
}
