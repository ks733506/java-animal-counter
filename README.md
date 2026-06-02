# Java Animal Counter

A fun and interactive Java application that demonstrates object-oriented programming principles through an animal counting game with a graphical user interface. Track sheep and alligators with dynamic interactions where alligators eat sheep!

## Overview

The Animal Counter project showcases core Java OOP concepts including:
- **Abstract Classes**: The `Animal` class provides a blueprint for different animal types
- **Inheritance**: Specific animal classes (`Sheep`, `Alligator`) extend the abstract `Animal` class
- **Interfaces**: The `Countable` interface defines a contract for countable animals
- **Encapsulation**: Protected data members and controlled access through public methods
- **Polymorphism**: Different animals implement counting behavior in different ways
- **GUI Development**: Interactive Swing-based graphical interface

## Features

- **Animal Tracking System**: Keep count of different animal populations
- **Sheep Counting**: Add 2 sheep at a time (they always come in pairs!)
- **Alligator Hunting**: Add alligators that eat sheep from the population
- **Predator-Prey Interaction**: Alligators automatically decrease sheep count when added
- **Visual Feedback**: Dialog boxes show real-time animal counts
- **Reset Functionality**: Clear counters and start fresh
- **Interactive GUI**: User-friendly buttons and display

## Project Structure

```
java-animal-counter/
├── src/
│   ├── module-info.java                    # Java module configuration
│   └── animalCounter/
│       ├── Animal.java                     # Abstract base class for all animals
│       ├── Sheep.java                      # Sheep implementation (adds 2 at a time)
│       ├── Alligator.java                  # Alligator implementation (eats sheep)
│       ├── Countable.java                  # Interface for countable animals
│       ├── AnimalCounterGUI.java           # GUI implementation
│       └── AnimalCounterGUIApp.java        # Application entry point
├── bin/                                    # Compiled class files
└── README.md
```

## Core Classes

### Animal.java (Abstract Base Class)
Provides the foundation for all animal types:
- **Field**: `protected int count` - Stores the animal population count
- **Methods**:
  - `resetCount()` - Sets the count to zero
  - `getCount()` - Returns the current count

### Countable.java (Interface)
Defines the contract for animals that can be counted:
- `void incrementCount()` - Abstract method each animal implements differently

### Sheep.java
Extends `Animal` and implements `Countable`:
- **Behavior**: Adds 2 sheep each time `incrementCount()` is called
- **GUI Feedback**: Shows message confirming sheep addition and total count
- Always come in pairs (realistic flock behavior!)

### Alligator.java
Extends `Animal` and implements `Countable`:
- **Behavior**: Adds 1 alligator and eats 1 sheep (if available)
- **Predator-Prey Logic**: 
  - If sheep available: alligator is added and sheep count decreases
  - If no sheep: alligator is still added but starves
- **GUI Feedback**: Shows appropriate message based on whether sheep were eaten

### AnimalCounterGUI.java
Provides the interactive graphical interface:
- Buttons to add sheep and alligators
- Buttons to reset sheep and alligator counts
- Real-time display of current animal counts
- Dialog boxes confirming actions

### AnimalCounterGUIApp.java
Application entry point that launches the GUI using Swing threading.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Eclipse IDE (recommended) or any Java compiler

### Compilation

**Using Eclipse:**
1. Import the project into Eclipse
2. The project will automatically compile
3. Right-click project → Run As → Java Application
4. Select `AnimalCounterGUIApp`

**Using Command Line:**
```bash
javac -d bin src/animalCounter/*.java src/module-info.java
```

### Running the Application

**Using Eclipse:**
- Right-click the project
- Select "Run As" → "Java Application"
- Choose `AnimalCounterGUIApp`

**Using Command Line:**
```bash
java -cp bin animalCounter.AnimalCounterGUIApp
```

## How to Use

1. **Launch the Application**
   - Run `AnimalCounterGUIApp`
   - A GUI window will appear

2. **Add Sheep**
   - Click the "Add Sheep" button
   - Each click adds 2 sheep to the flock
   - A dialog confirms the action and shows total sheep count

3. **Add Alligators**
   - Click the "Add Alligator" button
   - Each click adds 1 alligator
   - If sheep are available, one is eaten
   - A dialog shows the current counts

4. **Monitor Populations**
   - Watch the running totals update
   - See how the ecosystem changes as you add animals

5. **Reset Populations**
   - Use reset buttons to clear counters
   - Start a new simulation

## Animal Behavior

### Sheep Behavior
```
Action: Click "Add Sheep"
Result: Count increases by 2
Message: "Two sheep have been added. Total sheep: X"
```

### Alligator Behavior
```
Action: Click "Add Alligator"
If Sheep Available:
  - Alligator count: +1
  - Sheep count: -1
  - Message: "An alligator has been added. One sheep was eaten!"

If No Sheep Available:
  - Alligator count: +1
  - Sheep count: 0
  - Message: "An alligator has been added, but there are no sheep left to eat."
```

## Example Simulation

```
Initial State:
Sheep: 0
Alligators: 0

After clicking "Add Sheep":
Sheep: 2
Alligators: 0

After clicking "Add Sheep" again:
Sheep: 4
Alligators: 0

After clicking "Add Alligator":
Sheep: 3 (one eaten)
Alligators: 1

After clicking "Add Alligator" twice more:
Sheep: 1 (two more eaten)
Alligators: 3

After clicking "Add Alligator" again (no sheep left):
Sheep: 1
Alligators: 4 (alligator added but nothing to eat)
```

## Learning Outcomes

This project is ideal for learning:
- Abstract classes and their purpose in creating type hierarchies
- Inheritance and how subclasses extend base classes
- Interface implementation and polymorphism
- Java Swing GUI development
- Event-driven programming
- Object relationships and dependencies
- Encapsulation and protected access modifiers

## Methods Reference

### Animal Class
- `void resetCount()` - Sets count to 0
- `int getCount()` - Returns current count

### Countable Interface
- `void incrementCount()` - Increases count (implemented differently by each animal)

### Sheep Class (extends Animal)
- `incrementCount()` - Adds 2 sheep to the flock

### Alligator Class (extends Animal)
- `incrementCount()` - Adds 1 alligator and eats 1 sheep if available

## Potential Extensions

- Add more animal types (lions, zebras, etc.)
- Implement different hunting strategies
- Add food/energy systems
- Create population graphs
- Add simulation speed control
- Implement genetic traits
- Add environmental factors (drought, seasons)

## Design Patterns

- **Strategy Pattern**: Different animals use different counting strategies
- **Template Method**: Abstract class provides structure for concrete implementations
- **Observer Pattern**: GUI observes animal population changes

## Author

Created by: ks733506

## License

This project is open source and available for educational purposes.

## Technical Details

- **GUI Framework**: Java Swing
- **Threading**: Uses `SwingUtilities.invokeLater()` for thread-safe GUI initialization
- **Dialog Boxes**: Uses `JOptionPane` for user feedback
- **Module System**: Requires JDK 9+ for module support

---

**Note**: This is an educational project designed to demonstrate Java OOP concepts through an interactive simulation. Feel free to extend it with additional animal types, behaviors, or ecosystem dynamics!

**Last Updated**: June 2, 2026
