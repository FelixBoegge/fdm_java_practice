package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import lambdas.Person;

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
		
		Person[] personArray = {person1,person2, person3, person4, person5, person6, person7};
		
		List<String> firstNamesOver30 = new ArrayList<>();
		for (Person person : listOfPeople) {
			if (person.getAge()>= 30) {
				firstNamesOver30.add(person.getFirstName());
			}
		}
		System.out.println(firstNamesOver30);
		System.out.println("-------------------------------");
		List<String> firstNamesOver30Stream = listOfPeople.stream()
				.filter(person -> person.getAge() >= 30)
				.map(person -> person.getFirstName())
				.collect(Collectors.toList());
		System.out.println(firstNamesOver30Stream);
		
		System.out.println(Arrays.stream(personArray)
				.filter(person -> person.getAge() >= 30)
				.map(person -> person.getFirstName())
				.filter(firstName -> firstName.startsWith("J"))
				.distinct()
				.collect(Collectors.toList()));
		
		Predicate<Person> oldEnoughToDrinkInAmerica = p1 -> p1.getAge() >= 21;
		
		Stream<Person> personStream = listOfPeople.stream();
		
		List<Person> peopleOver21 = personStream.filter(oldEnoughToDrinkInAmerica).collect(Collectors.toList());
		System.out.println(peopleOver21);
		
		Function<Person, String> getFullName = person ->  person.getFirstName() + " " + person.getLastName();
		
		listOfPeople.stream().map(getFullName).forEach(name -> System.out.println(name));
		
		Random random = new Random();
		random.ints().limit(10).forEach(System.out::println);
		
		System.out.println("Random ints end.");
		
		int[] ints = {1,4,23,5,3,2,6,3,67,8,54,8};
		System.out.println(Arrays.stream(ints).count());
		System.out.println(Arrays.stream(ints).max());
		
		Stream<Integer>stream;
		
		
		OptionalDouble averageAge = listOfPeople.stream().mapToInt(person -> person.getAge()).average();
		System.out.println(averageAge.getAsDouble());
		OptionalInt maxAge = listOfPeople.stream().mapToInt(p -> p.getAge()).max();
		System.out.println(maxAge.getAsInt());
	}

}
