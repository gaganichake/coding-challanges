package com.codingchallanges.designing;

import java.util.SortedSet;
import java.util.TreeSet;

import static java.lang.System.Logger.Level.INFO;

public class ParkingLotProblem {
	private static final System.Logger LOGGER = System.getLogger(ParkingLotProblem.class.getName());

	private final SortedSet<Integer> availableLots = new TreeSet<>();
//	private final List<Integer> busySlots = new ArrayList<>();
	
	public ParkingLotProblem() {
		for(int i = 0; i < 5; i++) {
			availableLots.add(i);
		}
	}
	
	public int getParkinglot() {
		
		int lotNumber = availableLots.first();
//		busySlots.add(lotNumber);
		availableLots.remove(lotNumber);
		
		return lotNumber;
	}
	
	public void exitParkingLot(Integer lotNumber) {
		
//		busySlots.remove(lotNumber);
		availableLots.add(lotNumber);
	}
	
	public static void main(String[] args) {
		
		ParkingLotProblem parkingLotProblem = new ParkingLotProblem(); 
		
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Get parking ticket: " + parkingLotProblem.getParkinglot());
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Get parking ticket: " + parkingLotProblem.getParkinglot());
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Exit parking lot: 1");
		parkingLotProblem.exitParkingLot(1);
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Get parking ticket: " + parkingLotProblem.getParkinglot());
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Get parking ticket: " + parkingLotProblem.getParkinglot());
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Get parking ticket: " + parkingLotProblem.getParkinglot());
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Get parking ticket: " + parkingLotProblem.getParkinglot());
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Exit parking lot: 4");
		parkingLotProblem.exitParkingLot(4);
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Exit parking lot: 2");
		parkingLotProblem.exitParkingLot(2);
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Exit parking lot: 0");
		parkingLotProblem.exitParkingLot(0);
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Exit parking lot: 1");
		parkingLotProblem.exitParkingLot(1);
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
		LOGGER.log(INFO, "Exit parking lot: 3");
		parkingLotProblem.exitParkingLot(3);
		LOGGER.log(INFO, "Available Lots: " + parkingLotProblem.availableLots);
		LOGGER.log(INFO, "------------------------------");
		
	}

}
