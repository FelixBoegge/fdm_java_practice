package lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Runner {

	public static void main(String[] args) {
		Person person1 = new Person("John", "Doe", 35);
		Person person2 = new Person("Jane", "Doe", 24);
		Person person3 = new Person("John", "Smith", 16);
		Person person4 = new Person("Alfred", "Hitch", 35);
		Person person5 = new Person("Jane", "Hitch", 35);
		Person person6 = new Person("John", "Wick", 45);
		Person person7 = new Person("Alfred", "Bond", 12);
		
		List<Person> listOfPeople = new ArrayList<>(
				Arrays.asList(person1, person2, person3, person4, person5, person6, person7));

		
		String fullNamePerson1 = getFullName(person1);
		System.out.println(fullNamePerson1);
		
		Function<Person, String> getFullNameLambda = person ->  person.getFirstName() + " " + person.getLastName();
		
		String fullNamePerson2 = getFullNameLambda.apply(person2);
		System.out.println(fullNamePerson2);
		
		BiFunction<Person, Integer, Integer> getYearsUntilRetirement =
				(person, retirementAge) -> retirementAge - person.getAge();
				
		System.out.println(getYearsUntilRetirement.apply(person6, 67));
	
		Predicate<Person> oldEnoughToDrinkInAmerica = p1 -> p1.getAge() >= 21;
		
		System.out.println("Person 4 can drink? " + oldEnoughToDrinkInAmerica.test(person4));
		System.out.println("Person 7 can drink? " + oldEnoughToDrinkInAmerica.test(person7));
		
		Consumer<Person> printName = person -> System.out.println(getFullNameLambda.apply(person));
		printName.accept(person6);
		
		BinaryOperator<Person> getYoungestPerson = 
				(personOne, personTwo) -> personOne.getAge() < personTwo.getAge() ? personOne : personTwo;
				
		System.out.println(getYoungestPerson.apply(person2, person5));
		
		System.out.println("--------------------------------------------------------------------");
		
		Consumer<Person> printPerson = person -> System.out.println(person);
		
		listOfPeople.forEach(printPerson);
		listOfPeople.forEach(person -> System.out.println(person));
		
		Comparator<Person> sortByAge = (p1, p2) -> p2.getAge() - p1.getAge();
		
		System.out.println("sorted list:");
		listOfPeople.sort(sortByAge);
		listOfPeople.forEach(printPerson);
		
		
		Map<Person, Integer> scoreOfPersons = new HashMap<>();
//		scoreOfPersons.put(person1, 3);
//		scoreOfPersons.put(person2, 6);
//		scoreOfPersons.put(person3, 5);
//		scoreOfPersons.put(person1, 7);
		
//		System.out.println(scoreOfPersons);
		
		BiFunction<Integer, Integer, Integer> addToScore = (scoreBefore, scoreToBeAdded) -> scoreBefore + scoreToBeAdded;
		
		scoreOfPersons.merge(person1, 3, addToScore);
		scoreOfPersons.merge(person2, 6, addToScore);
		scoreOfPersons.merge(person3, 5, addToScore);
		scoreOfPersons.merge(person1, 7, addToScore);
		
		System.out.println(scoreOfPersons);
		
		System.out.println("--------------------------------------------------------------------");
		
		Predicate<Person> olderThan18 = person -> person.getAge() >= 18;
		Predicate<Person> startsWithJ = person -> person.getFirstName().charAt(0) == 'J';
		
		Predicate<Person> older18AndStartWithJ = olderThan18.and(startsWithJ);
		
		System.out.println(older18AndStartWithJ.test(person1));
		System.out.println(older18AndStartWithJ.test(person3));
		System.out.println(older18AndStartWithJ.test(person4));
		
		Comparator<Person> sortByName = (p1, p2) -> p1.getFirstName().compareTo(p2.getFirstName());
		
		Comparator<Person> sortByNameThenAge = sortByName.thenComparing(sortByAge);
		
		listOfPeople.sort(sortByNameThenAge);
		listOfPeople.forEach(printPerson);
		
	}
	
	public static String getFullName(Person person) {
		return person.getFirstName() + " " + person.getLastName();
	}

}
