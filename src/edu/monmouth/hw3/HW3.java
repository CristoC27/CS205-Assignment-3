package edu.monmouth.hw3;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Properties;
import java.util.Scanner;

import edu.monmouth.owner.Owner;
import edu.monmouth.owner.OwnerException;
import edu.monmouth.vehicle.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

import java.util.Set;
import java.util.Iterator;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;




public class HW3 {

	public static void main(String[] args) {
		if(args.length != HW3Constants.REQUIREDARGS) {
			System.err.println("Give the name of a properties file and data file");
			System.exit(HW3Constants.BADARGS);
		}
		
		Properties prop = new Properties();
		try {
			  prop.load(new FileInputStream(args[0]));
			} 
		catch (IOException e) {
			System.err.println(e.getLocalizedMessage());
		}
		prop.list(System.out);
		
		try {
			PrintStream redirectStream = new PrintStream(prop.getProperty("LogFileName"));
			System.setOut(redirectStream);
			System.setErr(redirectStream);
		} catch(FileNotFoundException ioe) {
			System.err.println("Cannot redirect stderr and stdout " + ioe.getMessage());
			ioe.printStackTrace();
			System.exit(HW3Constants.BADREDIRECT);
		}
		
		
		
		try {
			Car c1 = new Car(PowerTypes.GASOLINE, 20);
			Car c2 = new Car(PowerTypes.GASOLINE, 20);
			Car c3 = new Car(PowerTypes.ELECTRICITY, 21);
			System.out.println("Test if Car c1 equals c2 (Should be true): " + c1.equals(c2));
			System.out.println("Test if Car c1 equals c3 (Should be false): " + c1.equals(c2));
			System.out.println("c1 hashcode: " + c1.hashCode());
			System.out.println("c2 hashcode: " + c2.hashCode());
			System.out.println("c3 hashcode: " + c3.hashCode());
			}
			catch(CarException e) {
				System.err.println(e.getLocalizedMessage());
			}
		
		
		File vehiclesFile = new File(args[1]);
		Map<Owner, Vehicle> map = new HashMap<>();
		try {
			Scanner reader = new Scanner(vehiclesFile);
			
			while(reader.hasNextLine()) {
				String line = reader.nextLine();
				if (line.length() == 0 || line.split(prop.getProperty("DelimiterBetweenOverAndVehicle")).length != 4) {
					continue;
				}
				else {
					String splitLine[] = line.split(prop.getProperty("KeyValueDelimiter"));
					String ownerData[] = splitLine[0].split(prop.getProperty("DelimiterBetweenOverAndVehicle"));
					String vehicleData[] = splitLine[1].split(prop.getProperty("DelimiterBetweenOverAndVehicle"));
					Owner owner = null;
					try {
						owner = new Owner(ownerData[0], Integer.valueOf(ownerData[1]));
					}
					catch(OwnerException e) {
						System.err.println(e.getLocalizedMessage());
					}
					
					if (vehicleData[0].equals("c")) {
						PowerTypes source = PowerTypes.valueOf(vehicleData[1]);
						int engineSize;
						try {
						engineSize = Integer.valueOf(vehicleData[2]);
						}
						catch (NumberFormatException e) {
							System.err.println(e.getMessage());
							continue;
						}
						try {
							Car c = new Car(source,engineSize);
							map.put(owner, c);
						}
						catch(CarException e) {
							System.err.println(e.getMessage());
						}
					}
					else if(vehicleData[0].equals("b")) {
						PowerTypes source = PowerTypes.valueOf(vehicleData[1]);
						int boatLength;
						try {
							boatLength = Integer.valueOf(vehicleData[2]);
						}
						catch (NumberFormatException e) {
							System.err.println(e.getMessage());
							continue;
						}
						try {
							Boat b = new Boat(source,boatLength);
							map.put(owner, b);

						}
						catch(BoatException e) {
							System.err.println(e.getMessage());
						}
					}
					else {
						continue;
					}
					
				}
			}
			
		}
		catch(FileNotFoundException e) {
			System.err.println(e.getMessage());
			}
		System.out.println("Number of pairs in HashMap: " + map.size());
		System.out.println("Key-value pairs in HashMap: " + map.toString());

		
		try {
		Owner alanTuring = new Owner("Alan Turing", 1912);
		Owner johnSmith = new Owner("John Smith", 2000);
		
		System.out.println("\nIs Alan Turing in the HashMap?: " + map.containsKey(alanTuring));
		System.out.println("Attempting to remove Alan Turing: " + map.remove(alanTuring));
		System.out.println("Key-value pairs after removing Alan Turing: " + map.toString());
		
		System.out.println("\nIs John Smith in the HashMap?: " + map.containsKey(johnSmith));
		System.out.println("Attempting to remove John Smith: " + map.remove(johnSmith));
		}
		catch(OwnerException e) {
			System.err.println(e.getLocalizedMessage());
		}
		
		System.out.println("\nAssignment 3 - Part 2:\n");
		
		Deque<Owner> owners = new ArrayDeque<>();
		Set<Owner> keys = map.keySet();
		Iterator<Owner> iter = keys.iterator();
		
		while(iter.hasNext()) {
			owners.push(iter.next());
		}
		
		while (true) {
			try {
				System.out.println(owners.pop());
			}
			catch(NoSuchElementException e) {
				System.out.println("Stack is empty!");
				break;
			}
		}
		
		
	}

}
