package com.fdmgroup.dependenciesExercises;

import com.fdmgroup.staticKeywordExercises.Employee;
import com.fdmgroup.staticKeywordExercises.EnergyMatterCalculator;

public class Runner {
	
	public static void main(String[] args) {
		// excercise 1
		
		// instantiate instances of HardDrive, Memory and Processor
		HardDrive hd1 = new HardDrive("Seagate", 2048);
		HardDrive hd2 = new HardDrive("Dell", 3072);
		Memory m1 = new Memory("Kingston", 4, 1600);
		Memory m2 = new Memory("Corsair", 8, 1333);
		Processor p1 = new Processor("Intel Xeon", 2.93, 6);
		Processor p2 = new Processor("Intel Celeron", 2.9, 2);
		
		// call all getter methods to verify whether the attributes of all instances have been initialized correctly
		// Hard Drives
		System.out.println(hd1.getMODEL());
		System.out.println(hd1.getCAPACITY());
		System.out.println(hd1.getUsedSpace());
		
		System.out.println(hd2.getMODEL());
		System.out.println(hd2.getCAPACITY());
		System.out.println(hd2.getUsedSpace());
		
		// Memories
		System.out.println(m1.getMODEL());
		System.out.println(m1.getCAPACITY());
		System.out.println(m1.getUsedSpace());
		System.out.println(m1.getSPEED());
		
		System.out.println(m2.getMODEL());
		System.out.println(m2.getCAPACITY());
		System.out.println(m2.getUsedSpace());
		System.out.println(m2.getSPEED());

		// Processors
		System.out.println(p1.getMODEL());
		System.out.println(p1.getSPEED());
		System.out.println(p1.getNUMBER_OF_CORES());
		
		System.out.println(p2.getMODEL());
		System.out.println(p2.getSPEED());
		System.out.println(p2.getNUMBER_OF_CORES());
		
		// change drive1's usedSpace to 50
		hd1.setUsedSpace(50);
		
		// check if drive1's usedSpace actually was set
		System.out.println(hd1.getUsedSpace());
		
		
		// excercise 2 part1
		
		double energy = EnergyMatterCalculator.matterToEnergy(1);
		double matter = EnergyMatterCalculator.energyToMatter(1);
		System.out.println("Eerngy: " + energy);
		System.out.println("Matter: " + matter);
		
		
		// exercise 2 part2
		Employee.setMinimumWage(9.53);
		Employee e1 = new Employee("John", "Engineer");
		Employee e2 = new Employee("Jim", "Doctor");
		Employee e3 = new Employee("Jack", "Architect");
		
		e1.setHourlyWage(8);
		e2.setHourlyWage(6.5);
		e3.setHourlyWage(12);
		
		System.out.println("Hourly wage for employee1: " + e1.getHourlyWage());
		System.out.println("Hourly wage for employee2: " + e2.getHourlyWage());
		System.out.println("Hourly wage for employee3: " + e3.getHourlyWage());
		
//		_________________________________________________________________________________________
		
		// exersice module8 - dependencies
		Computer cp1 = new Computer("Dell", hd1, m1, p1);
		Computer cp2 = new Computer("Lenovo", hd2, m2, p2);
		
		PowerSource ps = new PowerSource();
		ps.setWatts(500.0);
		cp1.getPower(ps);
		
		ComputerStore store = new ComputerStore("AppleStore");
		store.addComputer(cp1);
		store.addComputer(cp2);
		store.getAllComputers();
	}
}
