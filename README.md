# Live Football World Cup Scoreboard

A simple in-memory scoreboard library for live football matches.

## Features

* Start a match with two teams
* Update the score of an ongoing match
* Finish a match
* Display a summary of matches ordered by:

  * total score (descending)
  * most recently started match

## Technologies

* Java 17
* Maven
* JUnit 5

## Project Structure

src/main/java – application source code
src/test/java – unit tests

## Build and Run Tests

Run the following command:

mvn clean test

## Notes

* The scoreboard stores matches in memory.
* Basic validation is included (e.g. teams must be different, scores cannot be negative).
* The implementation is thread-safe.
