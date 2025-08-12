package com.fdmgroup.collectionExercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeSet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CollectionsTest {

	DummyClass dummy;

	@BeforeEach
	void setup() {
		dummy = new DummyClass();
	}

	@Test
	void test_Set_ReturnsNumberOfNamesExcludingDuplicates_WhenPassedMultipleNamesWithDuplicates() {
		HashSet<String> firstNames = new HashSet<>();
		List<String> testNames = new ArrayList<>(
				Arrays.asList("Felix", "Lukas", "Benny", "David", "Jonas", "Lukas", "Jonas", "Lukas"));
		firstNames = dummy.firstNames(testNames);
		assertEquals(5, firstNames.size());
	}

	@Test
	void test_HashMap_Returns13predefinedColors_WhenAssigningNamesOfColorsAsKeysAndJavaColorsAsValues() {
		HashMap<String, java.awt.Color> colors = new HashMap<>();
		HashMap<String, java.awt.Color> correctColors = new HashMap<>();
		colors = dummy.getColors();
		correctColors.put("red", java.awt.Color.red);
		correctColors.put("green", java.awt.Color.green);
		correctColors.put("blue", java.awt.Color.blue);
		correctColors.put("magenta", java.awt.Color.magenta);
		correctColors.put("cyan", java.awt.Color.cyan);
		correctColors.put("yellow", java.awt.Color.yellow);
		correctColors.put("black", java.awt.Color.black);
		correctColors.put("white", java.awt.Color.white);
		correctColors.put("gray", java.awt.Color.gray);
		correctColors.put("darkGray", java.awt.Color.darkGray);
		correctColors.put("lightGray", java.awt.Color.lightGray);
		correctColors.put("orange", java.awt.Color.orange);
		correctColors.put("pink", java.awt.Color.pink);
		assertEquals(correctColors, colors);
	}

	@Test
	void test_ReturnsTheNumberOfOccuranceOfEachLetter_WhenPassedInASentence() {
		HashMap<Character, Integer> letterCount = new HashMap<>();
		HashMap<Character, Integer> correctLetterCount = new HashMap<>();
		correctLetterCount.put('H', 2);
		correctLetterCount.put('E', 3);
		correctLetterCount.put('L', 2);
		correctLetterCount.put('O', 1);
		correctLetterCount.put('T', 1);
		correctLetterCount.put('R', 1);
		correctLetterCount.put(' ', 1);
		letterCount = dummy.countLetters("HELLO THERE");
		assertEquals(correctLetterCount, letterCount);
	}

	@Test
	void test_ReturnsNumberOfWordsRegardlessOfUpperLowerCase_WhenPassedInASentence() {
		HashMap<String, Integer> wordCount = new HashMap<>();
		HashMap<String, Integer> correctWwordCount = new HashMap<>();
		correctWwordCount.put("dog", 1);
		correctWwordCount.put("is", 1);
		correctWwordCount.put("brown", 2);
		correctWwordCount.put("the", 3);
		wordCount = dummy.countWords("The the THE dog is brown BrOwN.");
		assertEquals(correctWwordCount, wordCount);
	}

	@Test
	void test_ReturnsReversedCopyOfLinkedList_WhenPassedOverALinkedList() {
		LinkedList<Integer> LinkedList = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
		LinkedList<Integer> correctReversedLinkedList = new LinkedList<>(Arrays.asList(5, 4, 3, 2, 1));
		LinkedList<Integer> reversedLinkedList = new LinkedList<>();
		reversedLinkedList = dummy.reverseLinkedList(LinkedList);
		assertEquals(correctReversedLinkedList, reversedLinkedList);
	}

	@Test
	void test_ReturnsTreeSetWithTokenizedLineOfInput_WhenUserPassesInALineOfCharacters() {
		TreeSet<String> words = new TreeSet<>();
		TreeSet<String> correctTreeSet = new TreeSet<>();
		String line = "wild wild west is wild or west north south east east or west wild";

		for (String word : line.replaceAll("\\p{Punct}", "").toLowerCase().split(" ")) {
			correctTreeSet.add(word);
		}
		words = dummy.tokenize(line);
		assertEquals(correctTreeSet, words);
	}

}
