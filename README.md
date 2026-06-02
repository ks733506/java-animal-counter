# Java Animal Counter

A Java application for tracking and counting different types of animals using object-oriented programming principles.

## Overview

The Animal Counter project demonstrates core Java concepts including:
- **Abstract Classes**: The `Animal` class provides a blueprint for different animal types
- **Inheritance**: Specific animal classes extend the abstract `Animal` class
- **Encapsulation**: Protected data members and public methods for controlled access
- **Object-Oriented Design**: Clean separation of concerns with reusable components

## Project Structure

```
java-animal-counter/
├── src/
│   └── animalCounter/
│       ├── Animal.java          # Abstract base class for all animals
│       ├── Alligator.java       # Alligator implementation
│       ├── Sheep.java           # Sheep implementation
│       └── AnimalCounter.java   # Main application class
└── README.md
```

## Key Components

### Animal.java
The abstract base class that defines the contract for all animal types:
- `count`: Protected integer to track the number of animals
- `resetCount()`: Resets the animal count to zero
- `getCount()`: Returns the current count of animals

## Features

- **Counter System**: Keep track of different animal populations
- **Extensible Design**: Easy to add new animal types by extending the `Animal` class
- **Simple API**: Straightforward methods for counting and resetting

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- A Java IDE or text editor of your choice

### Compilation

```bash
javac -d bin src/animalCounter/*.java
```

### Running the Application

```bash
java -cp bin animalCounter.AnimalCounter
```

## Usage Example

```java
// Create instances of different animals
Animal alligators = new Alligator();
Animal sheep = new Sheep();

// Use the counter methods
alligators.resetCount();
int count = alligators.getCount();
```

## Methods

### Animal (Abstract Class)
- `void resetCount()` - Sets the animal count to zero
- `int getCount()` - Returns the current count of animals

## Learning Outcomes

This project is ideal for learning:
- Abstract classes and their purpose
- Inheritance and polymorphism
- Encapsulation and access modifiers
- Object-oriented design patterns

## License

This project is open source and available for educational purposes.

## Author

Created by [ks733506](https://github.com/ks733506)

---

**Note**: This is an educational project designed to demonstrate Java OOP concepts. Feel free to extend it with additional animal types or features!
