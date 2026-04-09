# 💰 Smart Expense Tracker + Calculator
**Author:** Pravinsankar A.G  
**Tech:** Java · OOP · ArrayList · HashMap · Collections · File Persistence

## Features
- ➕ Add income & expense transactions
- 📋 View all transactions (latest first)
- 🗑  Delete transactions
- 📊 Category-wise expense report with bar chart
- 📅 Monthly income vs expense summary
- 🧮 Built-in calculator with quick-add to tracker

## How to Run

```bash
cd src
javac Transaction.java Calculator.java SmartExpenseTracker.java
java SmartExpenseTracker
```

## Project Structure
```
SmartExpenseTracker/
└── src/
    ├── Transaction.java         # Transaction model (Income / Expense)
    ├── Calculator.java          # CLI calculator utility
    └── SmartExpenseTracker.java # Main app & menu system
```

## Concepts Used
- Object-Oriented Programming (Enum, Classes, Encapsulation)
- Java Collections — `ArrayList`, `HashMap`, `LinkedHashMap`, `TreeMap`
- Java Streams — `filter()`, `sorted()`, `mapToDouble()`, `Collectors`
- `java.time.LocalDate` for date defaults
- Console-based menu-driven UI
