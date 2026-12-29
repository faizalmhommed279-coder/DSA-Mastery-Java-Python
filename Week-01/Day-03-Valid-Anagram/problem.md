LeetCode #242 – Valid Anagram

Problem Information

- LeetCode Number: 242
- Problem Name: Valid Anagram
- Difficulty: Easy
- Topics: String, HashMap, Sorting
- Languages: Python, Java
- Submission Status: Accepted in both languages

"LeetCode Problem Link" (https://leetcode.com/problems/valid-anagram/)

1. Problem Statement

Given two strings "s" and "t", return "true" if "t" is an anagram of "s", and "false" otherwise.

An anagram contains exactly the same characters with the same frequencies, but the characters may appear in a different order.

2. Examples

Example 1

Input:

s = "anagram"
t = "nagaram"

Output:

true

Example 2

Input:

s = "rat"
t = "car"

Output:

false

3. Approach – Character Frequency Counting

Concept

Use a HashMap or dictionary to count how many times each character appears in the first string.

Then traverse the second string and decrease the corresponding frequency.

If a character is missing or its frequency is already zero, the strings are not anagrams.

4. Algorithm

1. Compare the lengths of both strings.
2. If their lengths differ, return "false".
3. Create an empty frequency map.
4. Traverse string "s" and count every character.
5. Traverse string "t".
6. If a character is missing from the map, return "false".
7. If its frequency is zero, return "false".
8. Otherwise, decrease its frequency by one.
9. If all characters are processed successfully, return "true".

5. Dry Run

Input:

s = "aab"
t = "aba"

Initial frequency map:

{a=2, b=1}

Character in t| Frequency after processing
a| {a=1, b=1}
b| {a=1, b=0}
a| {a=0, b=0}

All characters match.

Output: "true".

6. Language Implementations

Python

Uses:

- Dictionary "{}".
- "char in frequency".
- "frequency[char]".
- Frequency increment and decrement.

See "Python/solution.py".

Java

Uses:

- "HashMap<Character, Integer>".
- "containsKey()".
- "get()".
- "put()".

See "Java/Solution.java".

7. Complexity Analysis

Let n be the length of each string.

- Time Complexity: O(n) average.
- Auxiliary Space Complexity: O(k), where k is the number of distinct characters stored.

8. What I Learned

- Character frequency counting.
- Dictionary and HashMap operations.
- Iterating through strings.
- Comparing character frequencies.
- Early return when a mismatch is found.
- Java Character and Integer wrapper classes.
- Time and space complexity.

9. Important Learning

Two strings are anagrams only when:

- Their lengths are equal.
- They contain the same characters.
- Every character has the same frequency.

Checking only the string lengths is not sufficient.

Submission Status

- [x] Python optimized solution accepted
- [x] Java optimized solution accepted