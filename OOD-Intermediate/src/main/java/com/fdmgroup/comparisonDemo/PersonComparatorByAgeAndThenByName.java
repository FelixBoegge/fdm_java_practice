package com.fdmgroup.comparisonDemo;

import java.util.Comparator;

public class PersonComparatorByAgeAndThenByName implements Comparator<Person> {

	@Override
	public int compare(Person person1, Person person2) {
		if (person1.getAge() == person2.getAge()) {
			return person1.getName().compareTo(person2.getName());
		}
		return person1.getAge() - person2.getAge();
	}

}
