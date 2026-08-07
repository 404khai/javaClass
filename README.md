# Java Class — OOP & Arrays

Teaching materials for Aptech Java classes. This repo starts with the basics of Java, then moves into **Object-Oriented Programming (OOP)**, and later covers **arrays** and user input with `Scanner`.

---

## Getting Started

Each file is a standalone program. Compile and run from the project folder:

```bash
javac Student.java Main.java
java Main
```

Replace `Main` with any class that contains a `main` method:

```bash
javac OneDArr.java
java OneDArr
```

---

## What Is OOP?

**Object-Oriented Programming** is a way of writing programs by modeling real-world things as **objects**. Each object belongs to a **class** — a blueprint that defines what data it holds and what it can do.

Instead of scattering variables and logic everywhere, you group related data and behavior together inside a class, then create **objects** from that class when you need them.

**Example from this repo:** `Student` is the class (blueprint). `Student student1 = new Student();` in `Main.java` creates an actual student object in memory.

---

## Classes, Objects & Constructors

### Class

A class defines **fields** (data) and **methods** (behavior).

See `Student.java`:

- **Fields:** `name`, `age`, `course`
- **Methods:** `getAge()`, `setAge()`, and (when uncommented) `display()`

### Object

An **object** is an **instance** of a class — a real copy created at runtime.

```java
Student student1 = new Student();
```

- `Student` — the class (type)
- `student1` — the reference (variable name)
- `new Student()` — creates the object and calls the constructor

### Constructor

A **constructor** is a special method that runs **automatically** when you create an object with `new`. It has the **same name as the class** and **no return type**.

Purpose:

- Initialize object fields
- Set starting values so the object is ready to use

```java
Student(String studentName, int studentAge, String studentCourse) {
    name = studentName;
    age = studentAge;
    course = studentCourse;
}
```

When you write `new Student("Jude", 20, "ADSE")`, Java calls this constructor and sets all three fields in one step.

A **default constructor** (no parameters) is provided automatically if you do not define any constructor. Once you add your own constructors, Java stops providing the default one unless you write it yourself.

---

## Constructor Overloading

**Constructor overloading** means defining **multiple constructors** in the same class with **different parameter lists** (different number or types of arguments).

Java picks the correct constructor based on what you pass to `new`.

Examples from `Student.java` (currently commented for practice):

```java
Student() { }                              // no arguments

Student(String name) {
    this.name = name;
}

Student(String name, int age) {
    this.name = name;
    this.age = age;
}

Student(String name, int age, String course) {
    this.name = name;
    this.age = age;
    this.course = course;
}
```

Usage:

```java
Student s1 = new Student();
Student s2 = new Student("Gerald");
Student s3 = new Student("Jesse", 13);
Student s4 = new Student("Jude", 20, "ADSE");
```

This is useful when you want flexible ways to create objects — full details, partial details, or defaults.

---

## The Four Pillars of OOP

| Pillar | Meaning | Example in this repo |
|--------|---------|----------------------|
| **Encapsulation** | Hide internal data; control access through methods | `private` fields in `Student.java` + `getAge()` / `setAge()` |
| **Inheritance** | A class extends another and reuses/extends its behavior | Not shown yet — e.g. `GraduateStudent extends Student` |
| **Polymorphism** | Same interface, different behavior (method overriding/overloading) | Constructor overloading; method overriding comes with inheritance |
| **Abstraction** | Expose only what is needed; hide implementation details | Getters/setters hide how `age` is stored and validated |

### Encapsulation (covered in `Student.java`)

Fields are **`private`** so other classes cannot access them directly:

```java
private String name;
private int age;
private String course;
```

Access is controlled with **getters** and **setters**:

```java
public int getAge() {
    return age;
}

public void setAge(int age) {
    if (age >= 0) {
        this.age = age;
    } else {
        System.out.println("Invalid age");
    }
}
```

`Main.java` demonstrates this: `student1.setAge(-15)` is rejected; only valid ages are stored.

**Why it matters:** You protect data, validate input, and can change internal logic without breaking code that uses your class.


## File Guide

| File | Topic |
|------|--------|
| `Basic.java` | Hello World — first Java program |
| `Input.java` | Reading input with `Scanner` |
| `Student.java` | Class, encapsulation, getters/setters, constructors |
| `Main.java` | Creating objects, using setters/getters, constructor examples |
| `OneDArr.java` | One-dimensional arrays — declare, initialize, loop |
| `OneDArrwithScanner.java` | Fill a 1D array from user input |
| `MultiDArr.java` | 2D arrays (matrices) — declare and print |
| `MultiDArrwithScanner.java` | Fill a 2D array from user input |
| `ModifyElement.java` | Change elements in a 2D array by index |
| `MatrixSum.java` | Sum all elements in a matrix |
| `dsa.java` | Matrix practice (note: inner loop uses `row++` — review for bugs) |
| `test.java` | Extra 2D array + Scanner practice |

---

## Suggested Learning Order

1. **`Basic.java`** — syntax and `main`
2. **`Input.java`** — `Scanner` and strings
3. **`Student.java` + `Main.java`** — classes, objects, encapsulation, constructors
4. Uncomment constructors in `Student.java` and try overload examples in `Main.java`
5. **Array files** — 1D then 2D, with and without `Scanner`

---

## Key Terms

| Term | Definition |
|------|------------|
| **Class** | Blueprint for objects |
| **Object / Instance** | A concrete copy of a class created with `new` |
| **Constructor** | Special method called when an object is created |
| **Constructor overloading** | Multiple constructors, different parameter lists |
| **Encapsulation** | Private data + public methods to access it safely |
| **Getter** | Method that returns a field value |
| **Setter** | Method that updates a field (often with validation) |
| **`this`** | Refers to the current object (e.g. `this.age = age`) |

