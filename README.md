
# Ranked Choice Voting System (Java)

## Overview
This project implements a flexible ranked-choice voting system using object-oriented design principles.

The system allows voters to rank candidates by preference and determines the winner using interchangeable vote-counting strategies. The architecture demonstrates modular software design through the use of interfaces, strategy patterns, and exception handling.

Key concepts demonstrated include:
- interface-driven design
- strategy pattern implementation
- modular software architecture
- exception handling
- command-line interaction
- basic unit testing structure

---

## System Components

### VotingMachine.java
Provides a command-line interface allowing users to:
- nominate candidates
- cast ranked votes
- switch winner determination strategies
- compute election results

The interface continuously accepts user input until the program is terminated.


### ElectionData.java
Stores candidate vote counts and manages election state.

Responsibilities include:
- tracking vote totals
- validating candidate nominations
- delegating winner calculation to the selected strategy
- preventing duplicate candidate selections within a single vote

Implements encapsulation of voting logic and data structures.


### Votes.java
Stores vote counts for each candidate.

Tracks:
- first-choice votes
- second-choice votes
- third-choice votes

Provides controlled methods for incrementing vote counts.


### I3VoteStrategy.java
Defines the interface for winner selection algorithms.

Allows new strategies to be implemented without modifying the main voting system.

Demonstrates use of polymorphism and extensibility.


### Strategy Implementations

#### MostFirstVotesStrategy.java
Determines the winner based on majority first-choice votes.

A candidate must receive more than half of all first-choice votes to win.

#### MostAgreeableStrategy.java
Determines the winner based on the highest overall agreement level among ranked preferences.

Considers the strongest support across first, second, or third rankings.


### Custom Exceptions

#### AlreadyNominatedException.java
Thrown when attempting to nominate an already registered candidate.

#### CandidateNotNominatedException.java
Thrown when attempting to vote for a candidate who has not been nominated.

#### MoreThanOnceException.java
Thrown when a voter selects the same candidate more than once in a ranking.

These exceptions improve reliability and enforce valid input conditions.

---

## Algorithms and Concepts Demonstrated

### Object-Oriented Programming
Encapsulation of voting data and logic within structured classes.

### Strategy Pattern
Winner determination logic can be changed dynamically at runtime.

### Exception Handling
Ensures valid voting input and prevents inconsistent election states.

### Polymorphism
Multiple vote-counting strategies implement a shared interface.

### Command-Line Interface Design
Interactive program flow with structured user prompts.

---

## Project Structure

src/
├── VotingMachine.java
├── ElectionData.java
├── Votes.java
├── I3VoteStrategy.java
├── MostFirstVotesStrategy.java
├── MostAgreeableStrategy.java
├── AlreadyNominatedException.java
├── CandidateNotNominatedException.java
├── MoreThanOnceException.java

---

## How to Run

### Compile
javac *.java

### Run
java VotingMachine

---

## Example Workflow

1. Nominate candidates
2. Submit ranked votes
3. Select preferred winner calculation strategy
4. Compute election winner

The system dynamically updates vote counts and applies the selected strategy to determine the result.

---

## Technical Summary

| Component | Technique |
|----------|----------|
| architecture | object-oriented design |
| winner calculation | strategy pattern |
| input validation | custom exceptions |
| interaction | command-line interface |
| extensibility | interface-based polymorphism |

---

## Example Applications

Ranked voting systems:
- organizational elections
- academic committees
- preference-based surveys

Software design concepts:
- pluggable algorithms
- modular architecture
- extensible rule systems

---

## Author
Daniel Yin
