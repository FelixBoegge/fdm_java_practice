package com.fdmgroup.comparisonDemo;

public class Person implements Comparable<Person> {

	// attributes
	private String name;
	private int age;

	// constructor
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	// getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	
	@Override
	public int compareTo(Person otherPerson) {
		// sort by age ascending
		//return this.age - otherPerson.getAge();
		
		// sort by name ascending
		//return this.name.compareTo(otherPerson.getName());
		
		// sort by name first and then by age descending
		if (this.name.equals(otherPerson.getName())) {
			return otherPerson.getAge() - this.age;
		} else {
			return this.name.compareTo(otherPerson.getName());
		}
	}

}
