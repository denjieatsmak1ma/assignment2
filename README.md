Assignment 2: Vehicle Management System
A. Project Overview

This project demonstrates Object-Oriented Programming principles in Java, including inheritance, abstraction, composition, and aggregation.
The system models different types of vehicles using an abstract superclass and multiple subclasses.

B. Class Hierarchy

Vehicle (abstract class)
Contains common fields (brand, year), abstract methods (startEngine, stopEngine), and a concrete method displayInfo.

Car, Motorcycle, Truck
Subclasses of Vehicle that override engine methods and add specific fields.

Driver
Represents a driver associated with vehicles, demonstrating composition and aggregation.

C. Instructions to Compile and Run
javac *.java
java Main

D. Screenshots

Program output demonstrating vehicle behavior and driver assignment:

E. Reflection

Inheritance simplified the design by allowing common behavior to be reused in subclasses.
Method overriding helped customize behavior for each vehicle type.
The main challenge was correctly using protected access and managing relationships between drivers and vehicles.