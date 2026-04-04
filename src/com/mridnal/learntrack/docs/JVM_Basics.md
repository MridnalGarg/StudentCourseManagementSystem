## 1. JDK vs. JRE vs. JVM
Think of these as a set of nested boxes:

* **JDK (Java Development Kit):** It is a complete package of tools that contains everything you need 
* to **write** and **run** Java code (Compiler, Debugger, JRE).
* 
* **JRE (Java Runtime Environment):** This provides an environment consists of the libraries and the JVM needed 
* to **run** Java programs though You cannot write/compile code with just a JRE.
* 
* **JVM (Java Virtual Machine):** This is the engine that actually executes the code on your computer (Windows, Mac, or Linux).

## 2. What is Bytecode?
When you compile your Java code (e.g., `Student.java`), it doesn't turn into machine code (0s and 1s) immediately. 
Instead, it turns into **Bytecode** (a `.class` file).

Bytecode is the "Universal Language" that the JVM understands which is not specific to a computer hardware.

## 3. "Write Once, Run Anywhere"
It means that a developer can write and compile Java code on any choice of computer hardware (Windows, Mac or Linux) 
and that same compiled **bytecode** will run perfectly on any other machine/server without being changed.

This is possible because while the **bytecode** is the same for everyone, each operating system has its own specific **JVM**. 
The JVM acts as a translator and translates the bytecode into the specific instructions that the computer's hardware understands.