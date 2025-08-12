package com.fdmgroup.collectionExercise;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeSet;

public class DummyClass {
	
	public HashSet<String> firstNames(List<String> names) {
		HashSet<String> firstNames = new HashSet<>();
		for (String name : names) {
			firstNames.add(name);
		}
		return firstNames;
	}
	
	public HashMap<String, Color> getColors() {
		HashMap<String, java.awt.Color> colors = new HashMap<>();
		colors.put("red", java.awt.Color.red);
		colors.put("green", java.awt.Color.green);
		colors.put("blue", java.awt.Color.blue);
		colors.put("magenta", java.awt.Color.magenta);
		colors.put("cyan", java.awt.Color.cyan);
		colors.put("yellow", java.awt.Color.yellow);
		colors.put("black", java.awt.Color.black);
		colors.put("white", java.awt.Color.white);
		colors.put("gray", java.awt.Color.gray);
		colors.put("darkGray", java.awt.Color.darkGray);
		colors.put("lightGray", java.awt.Color.lightGray);
		colors.put("orange", java.awt.Color.orange);
		colors.put("pink", java.awt.Color.pink);
		return colors;
	}

	public HashMap<Character, Integer> countLetters(String sentence) {
		HashMap<Character, Integer> letterCount = new HashMap<>();
		for (char character : sentence.toCharArray()) {
			if (letterCount.containsKey(character)) {
				Integer count = letterCount.get(character);
				count ++;
				letterCount.put(character, count);
			} else {
				letterCount.put(character, 1);
			}
		}
		return letterCount;
	}

	
	public HashMap<String, Integer> countWords(String sentence) {
		String cleanSentence = sentence.replaceAll("\\p{Punct}", "").toLowerCase();
		HashMap<String, Integer> wordCount = new HashMap<>();
		for (String word : cleanSentence.split(" ")) {
			if (wordCount.containsKey(word)) {
				Integer count = wordCount.get(word);
				count ++;
				wordCount.put(word, count);
			} else {
				wordCount.put(word, 1);
			}
		}	
		return wordCount;
	}


	public LinkedList<Integer> reverseLinkedList(LinkedList<Integer> linkedList) {
		LinkedList<Integer> reversedLinkedList = new LinkedList<>();
		for (int i = linkedList.size()-1; i >= 0; i--) {
			reversedLinkedList.add(linkedList.get(i));
		}

		return reversedLinkedList;
	}

	public TreeSet<String> tokenize(String line) {
		TreeSet<String> words = new TreeSet<>();
	
		for (String word : line.replaceAll("\\p{Punct}", "").toLowerCase().split(" ")) {
			words.add(word);
		}
		return words;
	}

}
