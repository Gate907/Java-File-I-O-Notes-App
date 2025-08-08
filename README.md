# Java File I/O – Notes App

## 📌 Objective
Create a simple **text-based notes manager** using Java's file handling capabilities to **write** and **read** notes from a file.

---

## 🛠 Tools & Requirements
- **Java JDK** (version 8 or above)
- **VS Code** (or any Java IDE)
- **Terminal / Command Prompt**
- **Core Java I/O Classes** (`File`, `FileWriter`, `FileReader`, `BufferedReader`)

---

## 📂 Deliverables
- A working `.java` file (`FileIO.java`) that:
  1. Creates a text file if it doesn't exist.
  2. Writes notes to the file.
  3. Reads and displays notes from the file.

---

## 💡 Hints / Mini Guide
1. **Writing to a File**  
   Use `FileWriter` to store notes:
   ```java
   FileWriter fw = new FileWriter("notes.txt", true); // true = append mode
   fw.write("Your note here" + System.lineSeparator());
   fw.close();
