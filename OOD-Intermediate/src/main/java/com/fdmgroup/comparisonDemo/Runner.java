package com.fdmgroup.comparisonDemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Runner {

	public static void main(String[] args) {

		List<Double> doubles = new ArrayList<>(Arrays.asList(1.3, 0.1, 2.9, 5.7, 3.5));
		System.out.println(doubles);
		Collections.sort(doubles);
		System.out.println(doubles);

		System.out.println("------------------------------------------------------");

		Person person1 = new Person("Yasmym", 29);
		Person person2 = new Person("Steve", 29);
		Person person3 = new Person("Jane", 21);
		Person person4 = new Person("Yasmym", 21);
		Person person5 = new Person("Maya", 35);

		List<Person> people = new ArrayList<>(Arrays.asList(person1, person2, person3, person4, person5));
		System.out.println("Unsorted:");
		printDetails(people);

		System.out.println("----------------------------------------");
		Collections.sort(people);
		System.out.println("Sorted by name, then by age descending:");
		printDetails(people);

		System.out.println("----------------------------------------");
		Collections.sort(people, new PersonComparatorByAgeAndThenByName());
		System.out.println("Sorted by age, then by name:");
		printDetails(people);
		
		System.out.println("------------------------------------------------------");
		Set<Person> setOfPeople = new TreeSet<>(new PersonComparatorByAgeAndThenByName());
		setOfPeople.add(person1);
		setOfPeople.add(person2);
		setOfPeople.add(person3);
		setOfPeople.add(person4);
		setOfPeople.add(person5);
		
		printDetails(setOfPeople);
		
	}

	static void printDetails(Collection<Person> listOfPeople) {
		for (Person person : listOfPeople) {
			System.out.println(person.getName() + " - " + person.getAge());

		}
	}

}
