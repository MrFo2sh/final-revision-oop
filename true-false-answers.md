# OOP True/False Questions - ANSWER KEY

## Section 1: Multiple Choice True/False

Mark the correct statement:

- [ ] **A)** Final class can be extended, and final method cannot be overridden.  
      **❌ FALSE** - A final class **cannot** be extended. The second part is correct (final methods cannot be overridden).

- [x] **B)** A static method cannot be overridden.  
      **✅ TRUE** - Static methods are hidden, not overridden. They belong to the class, not the object, so polymorphism doesn't apply.

- [ ] **C)** A private data in a public class can be accessed by its subclasses, even if the subclasses are in a different package.  
      **❌ FALSE** - Private members are only accessible within the same class, not by subclasses.

- [x] **D)** An interface is for declaring common behavior for classes (including unrelated classes).  
      **✅ TRUE** - Interfaces define contracts that any class can implement, regardless of their inheritance hierarchy.

- [ ] **E)** An interface cannot be instantiated using the new operator, but you can still define its constructors.  
      **❌ FALSE** - Interfaces cannot be instantiated AND cannot have constructors (only classes can have constructors).

- [x] **F)** Abstract class can implement an interface while interface cannot extend an abstract class.  
      **✅ TRUE** - Abstract classes can implement interfaces. Interfaces can only extend other interfaces, not classes.

- [ ] **G)** A class can extends only one class while implements several classes.  
      **❌ FALSE** - A class extends one class but **implements** several **interfaces** (not classes).

- [x] **H)** In Java, an abstract class can contain non-abstract methods.  
      **✅ TRUE** - Abstract classes can have both abstract and concrete (non-abstract) methods.

- [ ] **I)** In Java, the StringBuilder class is immutable, similar to the String class.  
      **❌ FALSE** - StringBuilder is **mutable** (can be modified), while String is immutable.

- [ ] **J)** An arithmetic exception is thrown if you access an object through a reference variable before an object is assigned to it.  
      **❌ FALSE** - This throws a **NullPointerException**, not ArithmeticException. ArithmeticException is thrown for math errors like division by zero.

---

## Section 2: True/False with Corrections (Part 1)

1. **✅ TRUE**  
   Final class cannot be extended, and final method cannot be overridden.  
   **Justification:** The `final` keyword prevents inheritance for classes and overriding for methods.

2. **❌ FALSE**  
   You can use the protected modifier to prevent the data and methods from being accessed by subclasses.  
   **Correction:** The `protected` modifier **allows** subclasses to access the data and methods. Use `private` to prevent access from subclasses.

3. **❌ FALSE**  
   An instance variable is a variable shared by all instances of the same class.  
   **Correction:** A **static** variable is shared by all instances. An instance variable is unique to each object/instance.

4. **❌ FALSE**  
   You can override a static method defined in a superclass.  
   **Correction:** Static methods cannot be overridden; they can only be **hidden**. Static methods belong to the class, not the object.

5. **❌ FALSE**  
   Given the code: `String s = "a+b;-c".replaceAll("[+-;]", "OOP");`  
   The value of the string s after the given code execution is: `"abOOPOOPc"`.  
   **Correction:** The value is `"aOOPbOOPOOPc"` because `replaceAll()` replaces **each** character that matches the pattern `[+-;]` with "OOP". There are three matches: `+`, `;`, and `-`.

6. **❌ FALSE**  
   Given the string "Object Oriented Programming", the expression `"Object Oriented Programming".matches("Programming.*")` is true.  
   **Correction:** This is **false** because `matches()` requires the **entire string** to match the pattern. The pattern `"Programming.*"` expects the string to **start** with "Programming", but the actual string starts with "Object". To make it true, use `".*Programming.*"` or use `contains()` instead.

7. **❌ FALSE**  
   A class can extend to multiple classes and implement only one interface.  
   **Correction:** A class can extend **only one** class (single inheritance) but can implement **multiple** interfaces.

8. **❌ FALSE**  
   Overloading means to provide a new implementation for a method in the subclass.  
   **Correction:** That describes **overriding**. **Overloading** means having multiple methods with the same name but different parameters (signature) in the same class.

9. **✅ TRUE**  
   Polymorphism means that a variable of a supertype can refer to a subtype object.  
   **Justification:** This is the core concept of polymorphism - a parent reference can point to child objects, enabling dynamic method dispatch at runtime.

10. **❌ FALSE**  
    The keyword "this" refers to the superclass and can be used to invoke the superclass's methods and constructors.  
    **Correction:** The keyword `this` refers to the **current object/class**, not the superclass. Use `super` to refer to the superclass.

---

## Section 3: True/False with Corrections (Part 2)

**A. ❌ FALSE**  
A constructor can be inherited from a superclass.  
**Correction:** Constructors are **not inherited**. Each class must define its own constructors, though they can call the superclass constructor using `super()`.

**B. ✅ TRUE**  
Polymorphism allows objects to take on multiple forms at runtime.  
**Justification:** Polymorphism (specifically runtime/dynamic polymorphism) allows a parent reference to point to different child object types, and the actual method called is determined at runtime based on the object's actual type.

**C. ❌ FALSE**  
In Java, all exceptions are checked exceptions.  
**Correction:** Java has both **checked exceptions** (must be handled, e.g., IOException) and **unchecked exceptions** (RuntimeException and Error, don't require handling, e.g., NullPointerException, ArithmeticException).

**D. ❌ FALSE**  
An abstract class cannot have a constructor.  
**Correction:** Abstract classes **can** have constructors. These constructors are called when a subclass object is instantiated (via `super()`).

**E. ✅ TRUE**  
The super keyword in Java is used to access a parent class's methods and constructors.  
**Justification:** `super()` calls the parent constructor, and `super.method()` calls parent class methods.

**F. ❌ FALSE**  
A try block must always be followed by at least one catch block.  
**Correction:** A try block can be followed by either a `catch` block, a `finally` block, or both. Valid combinations: try-catch, try-finally, try-catch-finally.

**G. ✅ TRUE**  
A static block in Java is executed before the main method.  
**Justification:** Static blocks are executed when the class is loaded into memory, which happens before the `main()` method runs.

**H. ❌ FALSE**  
The default keyword in Java is used to specify default access modifiers for methods and variables.  
**Correction:** The `default` keyword is used in **interfaces** (Java 8+) to provide default implementations for methods, or in **switch** statements. Default access modifier (package-private) is specified by **omitting any modifier**, not by using the `default` keyword.

**I. ❌ FALSE**  
In Java, the StringBuilder class is immutable, similar to the String class.  
**Correction:** `StringBuilder` is **mutable** (its content can be changed). `String` is immutable (cannot be changed after creation). `StringBuffer` is also mutable but thread-safe.

**J. ✅ TRUE**  
The keyword final can be applied to classes, methods, and variables.  
**Justification:**

- `final` class: cannot be extended
- `final` method: cannot be overridden
- `final` variable: value cannot be changed (constant)

---

## Bonus Section: Additional OOP Questions - ANSWERS

**11. ✅ TRUE**  
Method overloading is resolved at compile-time, while method overriding is resolved at runtime.  
**Justification:** Overloading uses static binding (compile-time), while overriding uses dynamic binding (runtime polymorphism).

**12. ❌ FALSE**  
In Java, arrays are passed by value to methods.  
**Correction:** Arrays are passed by **reference** (technically, by value of the reference). Changes to array elements inside a method affect the original array.

**13. ✅ TRUE**  
The protected access modifier allows access within the same class, same package, and subclasses in different packages.  
**Justification:** Protected provides access to: same class, same package, and subclasses (even in different packages).

**14. ✅ TRUE**  
An interface can extend multiple interfaces in Java.  
**Justification:** While classes can only extend one class, interfaces can extend multiple interfaces using: `interface C extends A, B { }`

**15. ✅ TRUE**  
A subclass inherits private members from its superclass but cannot directly access them.  
**Justification:** Private members are inherited (exist in the object) but are not directly accessible. They can be accessed through public/protected getters/setters.

**16. ✅ TRUE**  
The finally block in a try-catch-finally statement is always executed, even if there is a return statement in the try block.  
**Justification:** The `finally` block executes regardless of exceptions or return statements (except for System.exit() or JVM crash).

**17. ❌ FALSE**  
Static methods can access instance variables directly.  
**Correction:** Static methods **cannot** access instance variables directly because static methods belong to the class, not to any specific object. They can only access static variables or instance variables through an object reference.

**18. ✅ TRUE**  
Composition represents a "has-a" relationship, while inheritance represents an "is-a" relationship.  
**Justification:**

- Composition: A car **has-a** engine (Engine is a field in Car)
- Inheritance: A dog **is-a** animal (Dog extends Animal)

**19. ❌ FALSE**  
In Java, you can have multiple public classes in a single source file.  
**Correction:** A Java source file can have only **one public class**, and the filename must match the public class name. You can have multiple non-public classes in the same file.

**20. ✅ TRUE**  
A class that implements an interface must provide implementations for all methods declared in the interface, unless the class is declared abstract.  
**Justification:** Concrete classes must implement all interface methods. Abstract classes can leave some methods unimplemented for their subclasses.

---

**Answer Summary:**

- **Section 1:** B, D, F, H are TRUE
- **Section 2:** Questions 1 and 9 are TRUE
- **Section 3:** B, E, G, J are TRUE
- **Bonus:** 11, 13, 14, 15, 16, 18, 20 are TRUE
