# Magic Apples (JavaBasics_Task_67_V0.1)

## 📖 Description
This project simulates the distribution of magical items where fractional parts are required. It highlights a common pitfall in Java: **integer division**, and demonstrates how to use **type casting** to obtain a precise `double` result from `int` operands.

## 📋 Requirements Compliance
Task 67:
**Calculate the precise share of 7 apples among 2 friends.**

**Requirements:**
- Declare `int totalApples = 7`.
- Declare `int numberOfFriends = 2`.
- Calculate the result as a `double` named `applesPerFriend`.
- Ensure the result is `3.5` (fractional) rather than `3.0` (integer).
- Output the exact value to the console.

## 🚀 Architectural Stack
- **Data Precision**: Preventing integer truncation by converting operands to 64-bit floating-point format.
- **Type Conversion**: Utilizing explicit casting operators `(double)` to control arithmetic behavior.

## 🏗️ Implementation Details
- **The Integer Trap**: In Java, `7 / 2` equals `3` because both numbers are integers.
- **The Solution**: By casting `totalApples` to `double`, the entire operation is promoted to double-precision math, resulting in `3.5`.

## 📋 Expected result
```text
Apples per friend: 3.5
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── MagicApples.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class MagicApples {
    public static void main(String[] args) {
        int totalApples = 7;
        int numberOfFriends = 2;

        double applesPerFriend = (double) totalApples / numberOfFriends;

        System.out.println("Apples per friend: " + applesPerFriend);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
