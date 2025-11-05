# 🃏 Multiplayer Card Game – Java Final Project

This project is a fully object-oriented **multiplayer card game** built in **Java**, featuring real-time network communication between a server and multiple clients.  
It showcases proficiency in core Java programming concepts including custom data structures, socket networking, graphical user interfaces (GUI), and multimedia integration.

---

## 🎯 Overview

The project simulates a digital card game that allows multiple players to connect over a network.  
It is designed with modular, scalable architecture separating logic, data handling, and user interface components.

---

## ⚙️ Key Features

- 🌐 **Client–Server Architecture** – Built using Java sockets for reliable communication  
- 🧩 **Custom Data Structures** – Implements `MyArrayList`, `MyHashMap`, `MyHashSet`, and `DLList` from scratch  
- 🎨 **Interactive GUI** – Built using Java Swing for both client and server screens  
- 🔊 **Audio Feedback** – Includes card dealing and action sounds (`click.wav`, `discard.wav`)  
- 🃏 **Card Management System** – Custom `Card` and `Game` classes manage deck logic, player hands, and actions  
- 💾 **Efficient Object Design** – Employs encapsulation, polymorphism, and reusable class structures  

---

## 🧩 Project Structure

```
FinalProject/
├── Card.java
├── CardTestFrame.java
├── Client.java
├── ClientScreen.java
├── Server.java
├── ServerScreen.java
├── ServerThread.java
├── Game.java
├── Manager.java
├── MyArrayList.java
├── MyHashMap.java
├── MyHashSet.java
├── DLList.java
├── MyPair.java
├── Cards/
│   ├── Spade.png
│   ├── Heart.png
│   ├── Diamond.png
│   └── Club.png
├── click.wav
├── discard.wav
└── balatro_bg.gif
```

---

## 🚀 Getting Started

### **1. Requirements**
- Java 8 or higher  
- Any IDE (Eclipse, IntelliJ IDEA, VS Code) or terminal environment  

### **2. Compile All Files**
```bash
javac *.java
```

### **3. Run the Server**
```bash
java Server
```

### **4. Run the Client(s)**
In separate terminal windows or machines:
```bash
java Client
```

Clients will connect to the host running the server via local or network IP.

---

## 💡 Design Principles

- **Object-Oriented Programming (OOP):** Classes are modular and reusable.  
- **Data Abstraction:** Custom-built structures mimic standard Java utilities for educational purposes.  
- **Network Handling:** Multithreaded server enables concurrent client sessions.  
- **User Experience:** Sound effects and GUI feedback enhance interactivity.

---

## 📸 Visuals

- **balatro_bg.gif:** Animated background for game ambiance  
- **Cards Folder:** Contains individual suit icons  
- **Client & Server Screens:** Interactive panels for managing gameplay  

---

## 🧑‍💻 Author

**Alvaro Aldana**  
Final project submission for **Quarter 3 – Java Programming**.  
Demonstrates applied understanding of algorithms, data structures, and networking fundamentals.

---

## 📝 License

This project is released for educational and portfolio use.  
Attribution is appreciated if code or design is reused in future projects.
