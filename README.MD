# Java RPG Battle Simulation ⚔️

This is a simple Java console project that demonstrates core Object-Oriented Programming (OOP) concepts using a small RPG-style battle system.

## 🚀 Concepts Demonstrated

### 1. Inheritance

All characters extend the abstract `Hero` class:

* Warrior
* Mage
* Archer

This allows them to share common properties like `name` and `health`.

### 2. Polymorphism (Runtime)

Each subclass provides its own implementation of the `attack()` method.
When heroes are stored in a `Hero[]` array, Java automatically calls the correct attack method at runtime.

### 3. Encapsulation

The `Hero` class controls how health is modified using the `takeDamage()` method instead of allowing direct access.

### 4. Abstraction

`Hero` is an abstract class and forces every subclass to implement `attack()`.

## 🕹️ How the Program Works

* A party of heroes is created (Archer, Mage, Warrior)
* The game runs for 3 rounds
* Each hero:

    * Attacks using their unique style
    * Takes damage every round

This simulates a simple turn-based RPG battle.

## ▶️ Example Output

-----Round 1-----
Captain fires a piercing arrow!
Captain took 2 Damage health is now 8
James casts a blazing fireball! (Mana Left: 30)
James took 2 Damage health is now 8
Farid swings a massive broadsword!
Farid took 2 Damage health is now 8

## 🎯 Purpose

This project is meant for learning and demonstrating:

* Java OOP design
* Class hierarchies
* Method overriding
* Clean console simulation logic

---

Feel free to expand this by adding:

* Enemies
* Healing abilities
* Critical hits
* Inventory system
* Game loop with user input
