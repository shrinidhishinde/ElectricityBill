# Electricity Bill Calculator

CIE-2 Activity-6, Object-Oriented Programming  
Name: Shrinidhi Shinde
Roll No: IT2159  
Class: S.Y. B.Tech

## About

A Java Swing desktop app that calculates a monthly electricity bill. You enter the customer details and the previous and current meter readings, and it prints a bill with the units used, the slab-wise energy charge, the fixed charge, the electricity duty and the total amount.

There are two connection types, Residential and Commercial, and each one has its own slab rates.

## Concepts used

- **Swing and AWT** for the window, labels, text fields, combo box, buttons and text area
- **Layout managers**: BorderLayout for the main frame, GridBagLayout for the input form, FlowLayout for the buttons
- **Event handling**: one ActionListener handles the Calculate, Clear and Exit buttons
- **Encapsulation**: the `Customer` class keeps its fields private and exposes getters
- **Abstraction and inheritance**: `Tariff` is an abstract class, and `ResidentialTariff` and `CommercialTariff` extend it
- **Polymorphism**: a `Tariff` reference points to whichever subclass matches the selected connection type
- **Exception handling**: invalid readings show an error dialog instead of crashing the app

## Files

| File | What it does |
|------|--------------|
| `ElectricityBillCalculator.java` | Main GUI window and event handling |
| `Customer.java` | Stores the customer details and works out the units consumed |
| `Tariff.java` | Abstract tariff class plus the Residential and Commercial slab rates |

## Tariff used

**Residential** (fixed charge Rs. 120)
| Units | Rate per unit |
|-------|---------------|
| 0 to 100 | Rs. 3.50 |
| 101 to 300 | Rs. 7.00 |
| 301 to 500 | Rs. 10.00 |
| Above 500 | Rs. 12.00 |

**Commercial** (fixed charge Rs. 400)
| Units | Rate per unit |
|-------|---------------|
| 0 to 200 | Rs. 8.00 |
| 201 to 500 | Rs. 11.00 |
| Above 500 | Rs. 14.00 |

An electricity duty of 16% is added on the energy charge.

## How to run

Java needs to be installed (JDK 8 or later).

```
javac *.java
java ElectricityBillCalculator
```

## Example

A residential customer using 250 units:
- Energy charge = (100 × 3.50) + (150 × 7.00) = Rs. 1400
- Fixed charge = Rs. 120
- Duty (16% of 1400) = Rs. 224
- **Total = Rs. 1744**

## Input checks

- Consumer number and name can't be empty
- Readings must be whole numbers and can't be negative
- The current reading can't be less than the previous reading
