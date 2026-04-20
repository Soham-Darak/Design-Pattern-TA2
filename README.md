# 🎮 Game Asset Management System
### Using Prototype Design Pattern (with Factory + Registry)

---

## 📌 Overview

This project demonstrates how design patterns can be applied in a real-world scenario like a **game asset management system**.

In modern games, assets such as characters, weapons, and skins are frequently created with similar configurations. Instead of creating these objects repeatedly from scratch, this project uses the Prototype Design Pattern to efficiently clone existing objects.

The system also integrates Factory Method and Registry concepts to make the architecture more scalable and organized.

---

## 🎯 Problem Statement

In game development, creating multiple instances of similar objects (like weapons or characters) can:

- Increase memory usage
- Slow down performance
- Lead to repetitive and complex code

For example:
- Creating 100 swords using constructors repeatedly is inefficient
- Managing object creation logic becomes messy

👉 We need a system that:
- Reuses existing objects
- Creates new objects efficiently
- Keeps the code clean and maintainable

---

## 💡 Solution

This project solves the problem using the Prototype Design Pattern, where:

- Predefined objects (prototypes) are stored
- New objects are created by cloning these prototypes
- No need to repeatedly call constructors

Additionally:
- A Registry stores all prototypes
- A Factory-like manager provides an interface to request objects

---

## 🧠 Design Patterns Used

### 🔹 Prototype Pattern (Main Pattern)
- Used to clone objects instead of creating new ones
- Implemented using \`cloneAsset()\` method

### 🔹 Factory Method Pattern (Support)
- GameManager acts as a factory
- Provides a simple interface to create assets

### 🔹 Registry Pattern
- AssetRegistry stores all predefined objects
- Works like a catalog of prototypes

### 🔹 Singleton (Implicit)
- Registry uses static methods and shared data
- Ensures only one central storage exists

---

## 🏗️ Project Structure

\`\`\`
project-root/
│
├── assets/
│   ├── Character.java
│   ├── Weapon.java
│   └── Skin.java
│
├── prototype/
│   └── GameAsset.java
│
├── registry/
│   └── AssetRegistry.java
│
├── manager/
│   ├── GameManager.java
│   └── InventoryManager.java
│
├── utils/
│   └── AssetLoader.java
│
└── Main.java (optional entry point)
\`\`\`

---

## 📂 Folder Explanation

### 🔹 prototype/
Contains the base abstract class GameAsset which defines cloning behavior.

### 🔹 assets/
Includes concrete classes:
- Character
- Weapon
- Skin  
  Each class implements cloning logic.

### 🔹 registry/
Stores predefined prototype objects and returns clones when requested.

### 🔹 manager/
- GameManager: Handles asset creation requests
- InventoryManager: Stores and displays created assets

### 🔹 utils/
AssetLoader simulates loading assets from configuration.

---

## ⚙️ How It Works

1. System initializes and loads assets
2. AssetRegistry stores prototype objects
3. User requests an asset (e.g., sword)
4. GameManager forwards request to registry
5. Registry returns a cloned object
6. Object is added to inventory
7. Inventory displays all assets

---

## 🔄 Flow Diagram (Conceptual)

\`\`\`
User Request
↓
GameManager (Factory)
↓
AssetRegistry (Prototype Storage)
↓
cloneAsset()
↓
New Object Created
↓
Inventory Manager
\`\`\`

---

## 🖥️ Sample Output

\`\`\`
Loading assets from configuration file...

Added to inventory.
Added to inventory.

--- Inventory ---
Character: Knight | Role: Tank | HP: 100
Weapon: Sword | Type: Melee | Damage: 50
\`\`\`

---

## 🚀 Key Features

- Efficient object creation using cloning
- Clean and scalable architecture
- Easy to extend (add new asset types)
- Real-world applicable design

---

## ⚖️ Advantages

- Reduces object creation cost
- Avoids repetitive code
- Improves performance
- Flexible and maintainable

---

## ⚠️ Limitations

- Cloning complex objects can be tricky
- Needs careful handling of deep vs shallow copies

---

## 🎓 Learning Outcome

- Understanding Prototype Design Pattern in real-world systems
- Combining multiple design patterns effectively
- Writing scalable and reusable code

---

## 🏁 Conclusion

This project demonstrates how Prototype Design Pattern, combined with Factory and Registry, helps efficiently manage and duplicate game assets without redundant object creation.

---

## 📌 Future Improvements

- Add GUI for asset selection
- Implement deep cloning
- Use database instead of static storage

---

## 👨‍💻 Author

Developed as part of a Design Patterns project.

