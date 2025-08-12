package com.fdmgroup.collectionsDemo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.TreeSet;

public class CollectionsDemo {
	
	public static void main(String[] args) {
		
		System.out.println("Linked List");
		LinkedList<Integer> linkedListOfIntegers = new LinkedList<>(Arrays.asList(1, 2, 3, 5, 71));
		System.out.println(linkedListOfIntegers);
		
//		linkedListOfIntegers = new ArrayList<>();
		
		System.out.println("-------------------------------------------------");
		
		System.out.println("Queue");
		// retrieve first value
		System.out.println("First element from the linked list is: " + linkedListOfIntegers.peek());
		System.out.println(linkedListOfIntegers);
		// retrieve and remove first value
		System.out.println("First element from the linked list is: " + linkedListOfIntegers.poll());
		System.out.println(linkedListOfIntegers);
		
		System.out.println("-------------------------------------------------");

		System.out.println("Priority Queue");
		PriorityQueue<Integer> priorityQueueOfIntegers = new PriorityQueue<>();
		priorityQueueOfIntegers.add(40);
		priorityQueueOfIntegers.add(20);
		priorityQueueOfIntegers.add(50);
		System.out.println(priorityQueueOfIntegers);
		priorityQueueOfIntegers.add(10);
		priorityQueueOfIntegers.add(5);
		System.out.println(priorityQueueOfIntegers);
		System.out.println(priorityQueueOfIntegers.poll());
		System.out.println(priorityQueueOfIntegers);
		
		System.out.println("-------------------------------------------------");

		System.out.println("Tree Set");
		TreeSet<Integer> treeSet = new TreeSet<>();
		treeSet.add(2);
		treeSet.add(3);
		treeSet.add(1);
		treeSet.add(9);
		treeSet.add(6);
		System.out.println(treeSet);
		
		System.out.println("-------------------------------------------------");

		System.out.println("Hash Set");
		HashSet<Integer> hashSet = new HashSet<>();
		hashSet.add(2);
		hashSet.add(3);
		hashSet.add(1);
		hashSet.add(9);
		hashSet.add(6);
		System.out.println(hashSet);
		hashSet.add(9);
		System.out.println(hashSet);
		
		System.out.println("-------------------------------------------------");

		System.out.println("Hash Map");
		HashMap<String, Double> studentGrades = new HashMap<>();
		studentGrades.put("Lukas", 9.5);
		studentGrades.put("Felix", 8.1);
		studentGrades.put("Benny", 8.5);
		studentGrades.put("Jonas", 7.3);
		studentGrades.put("David", 6.8);
		for (String name : studentGrades.keySet()) {
			System.out.println(name + " got " + studentGrades.get(name));
		}
	}

}
