LeetCode #217 – Contains Duplicate

Problem Information

- LeetCode Number: 217
- Problem Name: Contains Duplicate
- Difficulty: Easy
- Topics: Array, HashSet
- Languages: Python, Java
- Submission Status: Accepted in both languages

"LeetCode Problem Link" (https://leetcode.com/problems/contains-duplicate/)

1. Problem Statement

Given an integer array "nums", return "true" if any value appears at least twice.

Return "false" if every element is distinct.

2. Examples

Example 1

Input:

nums = [1, 2, 3, 1]

Output:

true

Explanation: The number 1 appears twice.

Example 2

Input:

nums = [1, 2, 3, 4]

Output:

false

Explanation: Every number appears only once.

3. Approach – HashSet

Concept

A HashSet stores unique elements.

Before inserting each number, check whether it already exists.

Algorithm

1. Create an empty HashSet.
2. Traverse the array.
3. Check whether the current number exists in the set.
4. If it exists, return "true".
5. Otherwise, insert the number.
6. If the loop finishes, return "false".

Dry Run

Input:

nums = [4, 7, 2, 7]

Current number| Already exists?| Set after processing
4| No| {4}
7| No| {4, 7}
2| No| {4, 7, 2}
7| Yes| Return true

4. Language Implementations

Python

Uses:

- "set()" to create a set.
- "num in seen" to check membership.
- "seen.add(num)" to insert a number.

See "Python/solution.py".

Java

Uses:

- "HashSet<Integer>" to create a set.
- "seen.contains(num)" to check membership.
- "seen.add(num)" to insert a number.

See "Java/Solution.java".

5. Complexity Analysis

- Average Time Complexity: O(n)
- Auxiliary Space Complexity: O(n)

Each array element is processed at most once, and HashSet operations take O(1) average time.

6. What I Learned

- Difference between HashSet and HashMap.
- How to detect duplicate values.
- Membership checking.
- Early return.
- Java HashSet implementation.
- Python set implementation.
- Time and space complexity.

7. Important Learning

- HashSet stores unique values.
- HashMap stores key-value pairs.
- Check before inserting to detect duplicates.
- A set stores values, not their original array indices.

Submission Status

- [x] Python optimized solution accepted
- [x] Java optimized solution accepted