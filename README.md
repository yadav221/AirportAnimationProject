# AirportAnimationProject

## Overview
This project is a simple Java Swing-based animation system that simulates airplanes taking off from a runway at an airport. It demonstrates core Object-Oriented Programming (OOP) concepts such as inheritance, abstraction, encapsulation, and polymorphism.

## Features
- Animated runway with moving airplanes (passenger and cargo types)
- Start, stop, and reset controls for the animation
- Adjustable animation speed (Slow, Medium, Fast)
- Clear demonstration of OOP principles in code structure

## How to Run
1. **Requirements:**
	- Java JDK 8 or higher
	- Any IDE (e.g., IntelliJ IDEA, Eclipse, NetBeans) or command line
2. **Compile:**
	- Compile all files in the `src/` directory:
	  ```
	  javac src/*.java
	  ```
3. **Run:**
	- Run the main class:
	  ```
	  java -cp src Main
	  ```

## File Structure
- `src/Main.java`: Entry point. Sets up the main window and initializes the panels.
- `src/AirportPanel.java`: Handles drawing the airport, airplanes, and animation logic.
- `src/ControlPanel.java`: Provides user controls (start, stop, reset, speed).
- `src/Airplane.java`: Abstract base class for airplanes (OOP abstraction).
- `src/PassengerAirplane.java`: Passenger airplane (inherits from Airplane).
- `src/CargoAirplane.java`: Cargo airplane (inherits from Airplane).
- `src/Runway.java`: Draws the runway and background.

## OOP Concepts Demonstrated
- **Abstraction:** `Airplane` is an abstract class.
- **Inheritance:** `PassengerAirplane` and `CargoAirplane` extend `Airplane`.
- **Polymorphism:** Each airplane type implements its own `draw()` method.
- **Encapsulation:** Airplane properties are protected and managed via methods.

## Screenshots
Screenshots of the running application can be found in the `Screenshots/` folder.

## Usage Instructions
1. Click **Start** to begin the animation.
2. Use the **Speed** dropdown to change animation speed.
3. Click **Stop** to pause, **Reset** to return airplanes to the start.

## For Instructors
- The code is well-commented to highlight OOP concepts.
- Each class is separated for clarity and easy grading.
- The UI is simple and intuitive for demonstration purposes.

---
**Author:** yadav221
**Course:** [Add your course name/number here]
**Date:** [Add submission date here]