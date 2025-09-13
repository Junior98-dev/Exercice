# Java OOP Exercises: Classes, Interfaces, and Inheritance

## Exercise 1: When to Choose Class or Interface

**Scenario:** You're designing a media player application.

**Tasks:**
1. Analyze these requirements and decide whether to use a class or interface for each:
   - Something that can play audio/video (has play(), pause(), stop() methods)
   - A media file with properties like filename, size, duration
   - Something that can be downloaded (has download() method)
   - A volume controller with volume level and mute/unmute functionality

2. **Implementation Challenge:**
   ```java
   // Complete this design decision:
   // Should MediaFile be a class or interface? Why?
   // Should Playable be a class or interface? Why?
   // Should Downloadable be a class or interface? Why?
   
   // Your implementation here:
   ```

**Questions to Consider:**
- Does it represent "is-a" or "can-do" relationship?
- Does it need to store state/data?
- Will there be multiple unrelated implementations?

---

## Exercise 2: Basic Inheritance

**Task:** Create a vehicle hierarchy.

```java
// Base class
class Vehicle {
    protected String brand;
    protected int year;
    
    // Add constructor
    // Add methods: start(), stop(), getInfo()
}

// TODO: Create subclasses
// 1. Car (add: numberOfDoors, transmission type)
// 2. Motorcycle (add: engineSize, hasWindshield)
// 3. Truck (add: cargoCapacity, numberOfAxles)

// Each subclass should:
// - Have appropriate constructors
// - Override getInfo() to include specific details
// - Add unique methods (e.g., Car.honk(), Motorcycle.wheelie(), Truck.loadCargo())
```

**Challenge Questions:**
1. What happens if you don't call `super()` in subclass constructors?
2. Can you access private fields from the parent class in subclasses?
3. What's the difference between `protected` and `public` inheritance?

---

## Exercise 3: Multiple Inheritance (Interface Implementation)

**Scenario:** Design a smart device system.

```java
// Define these interfaces:
interface Connectable {
    void connect();
    void disconnect();
    boolean isConnected();
}

interface Controllable {
    void turnOn();
    void turnOff();
    boolean isOn();
}

interface Updatable {
    void checkForUpdates();
    void installUpdate(String version);
    String getCurrentVersion();
}

// TODO: Create classes that implement multiple interfaces:
// 1. SmartTV (implements Connectable, Controllable, Updatable)
// 2. SmartSpeaker (implements Connectable, Controllable, Updatable)
// 3. Router (implements Connectable, Updatable)

// Challenge: Create a SmartHome class that manages all these devices
```

**Questions:**
1. Why can't Java have multiple class inheritance but allows multiple interface implementation?
2. What happens when two interfaces have methods with the same signature?
3. How would you handle conflicting default methods in interfaces?

---

## Exercise 4: Complex Interface Implementation

**Task:** Build a payment processing system.

```java
interface PaymentProcessor {
    boolean processPayment(double amount);
    void refund(String transactionId);
    default void logTransaction(String details) {
        System.out.println("Transaction: " + details);
    }
}

interface SecurityValidation {
    boolean validateUser(String userId);
    boolean detectFraud(double amount);
    default void securityLog(String event) {
        System.out.println("Security: " + event);
    }
}

// TODO: Implement these payment methods:
// 1. CreditCardProcessor
// 2. PayPalProcessor  
// 3. CryptoProcessor
// Each should implement both interfaces and handle their specific validation logic
```

**Advanced Challenge:**
Create a `PaymentGateway` class that uses all processors and demonstrate polymorphism.

---

## Exercise 5: Mandatory Super Constructor

**Debugging Exercise:** Fix the compilation errors.

```java
class Animal {
    private String species;
    private int age;
    
    public Animal(String species, int age) {
        this.species = species;
        this.age = age;
    }
    
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

// TODO: Fix this class (it won't compile!)
class Dog extends Animal {
    private String breed;
    
    public Dog(String breed) {
        this.breed = breed;
    }
    
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}

// TODO: Create a Cat class with proper constructor chaining
class Cat extends Animal {
    private boolean isIndoor;
    
    // Add constructors here
    // Challenge: Create multiple constructors using constructor chaining
}
```

**Questions:**
1. Why is the `super()` call mandatory?
2. What happens if the parent class has multiple constructors?
3. Can you call `super()` in the middle of a constructor?

---

## Exercise 6: Class Initialization Steps Tracing

**Task:** Predict the output and explain the initialization order.

```java
class Parent {
    private static String staticField = initStaticParent();
    private String instanceField = initInstanceParent();
    
    static {
        System.out.println("Parent static block");
    }
    
    {
        System.out.println("Parent instance block");
    }
    
    public Parent() {
        System.out.println("Parent constructor");
    }
    
    private static String initStaticParent() {
        System.out.println("Parent static field init");
        return "parent_static";
    }
    
    private String initInstanceParent() {
        System.out.println("Parent instance field init");
        return "parent_instance";
    }
}

class Child extends Parent {
    private static String staticField = initStaticChild();
    private String instanceField = initInstanceChild();
    
    static {
        System.out.println("Child static block");
    }
    
    {
        System.out.println("Child instance block");
    }
    
    public Child() {
        System.out.println("Child constructor");
    }
    
    private static String initStaticChild() {
        System.out.println("Child static field init");
        return "child_static";
    }
    
    private String initInstanceChild() {
        System.out.println("Child instance field init");
        return "child_instance";
    }
}

// TODO: Predict the output when running:
public class InitializationTest {
    public static void main(String[] args) {
        System.out.println("=== Creating first Child ===");
        Child child1 = new Child();
        System.out.println("\n=== Creating second Child ===");
        Child child2 = new Child();
    }
}
```

**Your Tasks:**
1. Write down your predicted output
2. Run the code and compare
3. Explain why static initialization happens only once
4. Explain the order of instance initialization

---

## Exercise 7: Object Initialization with Super Class

**Complex Scenario:** Build a game character system.

```java
abstract class GameObject {
    protected static int totalObjects = 0;
    protected final int id;
    protected String name;
    
    {
        totalObjects++;
        id = totalObjects;
        System.out.println("GameObject instance block - ID assigned: " + id);
    }
    
    public GameObject(String name) {
        this.name = name;
        System.out.println("GameObject constructor: " + name);
    }
    
    public abstract void performAction();
}

class Character extends GameObject {
    protected int health = initHealth();
    protected int level;
    
    {
        System.out.println("Character instance block");
    }
    
    public Character(String name, int level) {
        super(name);
        this.level = level;
        System.out.println("Character constructor: level " + level);
    }
    
    private int initHealth() {
        System.out.println("Character health initialization");
        return 100;
    }
    
    @Override
    public void performAction() {
        System.out.println(name + " performs a basic action");
    }
}

// TODO: Create a Warrior class that extends Character
// - Add: weapon (String), strength (int)
// - Override performAction() to show weapon attack
// - Add constructor that calls super appropriately
// - Add instance initialization block

// TODO: Create a Mage class that extends Character  
// - Add: spellPower (int), mana (int)
// - Override performAction() to cast spell
// - Initialize mana to 50 in field declaration
// - Add constructor with proper super call
```

**Trace Exercise:**
1. Predict the initialization order when creating: `Warrior warrior = new Warrior("Conan", 5, "Sword", 20);`
2. What's the value of `totalObjects` after creating 2 Warriors and 1 Mage?
3. Explain why instance blocks run before constructors but after super constructors.

---

## Exercise 8: Advanced Polymorphism

**Scenario:** Create a drawing application.

```java
// Base classes and interfaces
interface Drawable {
    void draw();
    default void rotate(int degrees) {
        System.out.println("Rotating by " + degrees + " degrees");
    }
}

interface Resizable {
    void resize(double factor);
}

abstract class Shape implements Drawable {
    protected String color;
    protected double x, y;
    
    public Shape(String color, double x, double y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }
    
    public abstract double getArea();
    
    public void move(double deltaX, double deltaY) {
        x += deltaX;
        y += deltaY;
    }
}

// TODO: Implement these classes:
// 1. Circle extends Shape implements Resizable
//    - Add radius field
//    - Implement all abstract methods
//    - resize() should change radius
//
// 2. Rectangle extends Shape implements Resizable  
//    - Add width, height fields
//    - Implement all abstract methods
//    - resize() should change both dimensions
//
// 3. Triangle extends Shape (not resizable)
//    - Add base, height fields
//    - Implement draw() and getArea()

// TODO: Create a Canvas class with these methods:
// - addShape(Shape shape)
// - drawAll() - calls draw() on all shapes
// - resizeAll(double factor) - resizes all Resizable shapes
// - getTotalArea() - sums area of all shapes
```

**Polymorphism Challenges:**
1. Create an array of different shapes and demonstrate polymorphism
2. Use `instanceof` to safely cast and call resize() only on Resizable shapes
3. Show method overriding vs method overloading
4. Demonstrate interface default method usage

---

## Exercise 9: Real-World Complex Example

**Project:** Build a company employee management system.

```java
// Base interface
interface Employee {
    double calculateSalary();
    void work();
    String getEmployeeInfo();
    
    default void attendMeeting() {
        System.out.println("Attending meeting");
    }
}

// Additional interfaces
interface Manager {
    void conductMeeting();
    void reviewEmployee(Employee emp);
}

interface Developer {
    void writeCode();
    void debugCode();
}

// TODO: Create this inheritance hierarchy:
// 
// Person (abstract class)
// ├── name, age, employeeId fields
// ├── abstract method: getRole()
// ├── concrete method: getPersonalInfo()
//
// FullTimeEmployee extends Person implements Employee
// ├── baseSalary, benefits fields
// ├── Implement calculateSalary() as baseSalary + benefits
//
// PartTimeEmployee extends Person implements Employee  
// ├── hourlyRate, hoursWorked fields
// ├── Implement calculateSalary() as hourlyRate * hoursWorked
//
// SoftwareDeveloper extends FullTimeEmployee implements Developer
// ├── programmingLanguages[] field
// ├── Override work() to include coding activities
//
// ProjectManager extends FullTimeEmployee implements Manager, Developer
// ├── teamSize field
// ├── Implement both Manager and Developer methods
// ├── Override calculateSalary() to include management bonus
```

**Advanced Tasks:**
1. Create a `Company` class that manages all employees
2. Implement method overloading for different types of employee creation
3. Use polymorphism to process different employee types uniformly
4. Handle the initialization order when creating a ProjectManager
5. Demonstrate casting between interface types

---

## Exercise 10: Initialization Order Debugging

**Debug Challenge:** Find and fix the issues in this code.

```java
class Base {
    protected int value = getValue();
    
    public Base() {
        System.out.println("Base constructor, value = " + value);
        initializeValue();
    }
    
    protected int getValue() {
        System.out.println("Base getValue() called");
        return 10;
    }
    
    protected void initializeValue() {
        value = 20;
        System.out.println("Base initializeValue(), value set to " + value);
    }
}

class Derived extends Base {
    private int multiplier = 3;
    
    public Derived() {
        System.out.println("Derived constructor, value = " + value + ", multiplier = " + multiplier);
    }
    
    @Override
    protected int getValue() {
        System.out.println("Derived getValue() called, multiplier = " + multiplier);
        return multiplier * 5;
    }
    
    @Override
    protected void initializeValue() {
        value = multiplier * 10;
        System.out.println("Derived initializeValue(), value set to " + value);
    }
}
```

**Your Tasks:**
1. Predict what happens when you create `new Derived()`
2. Identify the initialization problem
3. Explain why `multiplier` might be 0 when `getValue()` is called
4. Fix the code to avoid calling overridden methods during construction
5. Rewrite using proper initialization practices

---

## Exercise 11: Polymorphism Challenge

**Project:** Create a zoo management system.

```java
// TODO: Design and implement this system:

// 1. Animal base class with:
//    - name, species, age
//    - abstract methods: makeSound(), getFood()
//    - concrete method: sleep()

// 2. Interfaces:
//    - Flyable (fly(), land())
//    - Swimmable (swim(), dive())  
//    - Trainable (learn(String trick), performTrick())

// 3. Animal subclasses:
//    - Bird extends Animal implements Flyable
//    - Fish extends Animal implements Swimmable
//    - Dolphin extends Animal implements Swimmable, Trainable
//    - Penguin extends Bird implements Swimmable (but override fly() to throw exception)

// 4. Zoo class with:
//    - List of animals
//    - feedAllAnimals() - polymorphic feeding
//    - performAirShow() - only flying animals
//    - performAquaShow() - only swimming animals
//    - trainShow() - only trainable animals
```

**Polymorphism Challenges:**
1. Use instanceof safely to check capabilities
2. Demonstrate method overriding vs overloading
3. Show how the same method call behaves differently on different objects
4. Handle the Penguin special case (bird that can't fly)

---

## Exercise 12: Constructor Chaining Master Class

**Complex Initialization:** Build this step by step.

```java
class Device {
    protected final String serialNumber;
    protected String manufacturer;
    protected static int deviceCount = 0;
    
    static {
        System.out.println("Device class loaded");
    }
    
    {
        deviceCount++;
        System.out.println("Device instance block, count: " + deviceCount);
    }
    
    public Device(String serialNumber) {
        this(serialNumber, "Unknown");
    }
    
    public Device(String serialNumber, String manufacturer) {
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        System.out.println("Device constructor: " + serialNumber);
    }
}

// TODO: Complete the SmartPhone class
class SmartPhone extends Device {
    private String operatingSystem;
    private int batteryLevel = initBattery();
    
    // Add static block
    // Add instance block  
    // Add multiple constructors with proper chaining:
    //   - SmartPhone(String serialNumber)
    //   - SmartPhone(String serialNumber, String os)
    //   - SmartPhone(String serialNumber, String os, String manufacturer)
    
    private int initBattery() {
        System.out.println("Initializing battery");
        return 100;
    }
}

// TODO: Create iPhone class extending SmartPhone
// - Add iosVersion field
// - Implement constructor chaining
// - Add initialization blocks
```

**Tracing Exercise:**
Write out the complete initialization sequence when creating:
```java
iPhone myPhone = new iPhone("12345", "iOS 17.0", "Apple");
```
