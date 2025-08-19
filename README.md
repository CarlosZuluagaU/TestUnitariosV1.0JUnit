# TestUnitariosV1.0JUnit

Java Utility Class - JUnit 5 Tests
This project contains a comprehensive test suite using JUnit 5 to validate the functionality of a utility class named Example.java. The tests cover a variety of common helper methods, ensuring they behave as expected under different conditions, including valid inputs, edge cases, and invalid inputs that should throw exceptions.

Features Tested 🧪
The ExampleTest.java class provides test coverage for the following methods:

sumar(int a, int b):

Tests the basic addition of two integers.

checkPositivo(int num):

Verifies that the method correctly identifies non-negative numbers.

Ensures an IllegalArgumentException is thrown for negative inputs.

contarLetrasA(String word):

Counts the occurrences of the letter 'a' in a given string.

contieneElemento(List<String> list, String word):

Checks if a given string exists within a list of strings.

revertirCadena(String word):

Validates that a string is correctly reversed.

factorial(long num):

Calculates the factorial of a positive integer.

Ensures an IllegalArgumentException is thrown for negative numbers.

esPrimo(int num):

Determines if a number is prime, testing with prime, non-prime, zero, and one.

mensajeConRetraso():

Tests a method that simulates a delay before returning a specific message.

convertirAString(List<Integer> nums):

Verifies the conversion of a list of integers to a list of strings.

calcularMedia(List<Integer> list):

Calculates the average of a list of integers.

Checks that an IllegalArgumentException is thrown for null or empty lists.

convertirListaAString(List<String> list):

Tests the conversion of a list of strings into a single, formatted, uppercase string (e.g., [ITEM1, ITEM2]).

Prerequisites
Java (JDK 11 or newer)

Apache Maven

JUnit 5 (Jupiter API)

How to Run the Tests 🚀
To execute the test suite, navigate to the root directory of the project in your terminal and run the following Maven command:

Bash

mvn clean test
This command will compile the project, run all the tests defined in ExampleTest.java, and provide a summary of the results.
