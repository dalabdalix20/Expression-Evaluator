------------------------------------------------------------------------
CCS 270 | Data Structures and Algorithms | Fall 2026
College of Systems and Computer Engineering - Abdullah Al Salem University
------------------------------------------------------------------------

PROJECT TITLE:
Arithmetic Expression Evaluator: Comparative Analysis of Array-Based and Linked-List-Based Stacks

PURPOSE OF PROJECT:
This project implements and compares two generic custom Stack data structures—a dynamically resizing ArrayStack and a singly LinkedStack—to validate, convert (Infix to Postfix via Dijkstra's Shunting-Yard algorithm), and evaluate arithmetic expressions. It includes both an interactive live calculator and an automated 5-trial empirical timing benchmark.

VERSION or DATE:
Fall 2026 (Submitted: 12 December 2026)

AUTHORS:
- Student 1: Dareen Almutairi 2261100819
- Student 2: Rahmah Hassan Alajmi 2231122672
- Student 3: Samaa Sherif Hussein 2241100899
- Instructor: Dr. Abdullah Karar
- GitHub Repository: [Insert Your Public GitHub Link]

HOW TO START THIS PROJECT:
Option A (Using BlueJ):
1. Open BlueJ and select Project -> Open Project, then choose the 'CCS270_Project' folder.
2. Click 'Compile' to build all classes.
3. Right-click the 'Main' class and select 'void main(String[] args)', then click 'OK'.

Option B (Using Terminal / Command Prompt):
1. Navigate into the 'CCS270_Project' directory.
2. Compile all source files:   javac *.java
3. Run the main driver:        java Main

USER INSTRUCTIONS:
When the program starts, choose one of two modes in the console:
- Enter '1' for Interactive Mode: Type any arithmetic expression using numbers, +, -, *, /, ^, and parentheses (e.g., (3 + 4) * 2 ^ 3) to view syntax validation, postfix conversion, and calculated results from both ArrayStack and LinkedStack. Type 'exit' to quit.
- Enter '2' for Benchmark Mode: Automatically runs 5 timed trials across 5 increasing input sizes (n = 1,001 to 100,001 tokens) using System.nanoTime() and prints execution time tables for Infix-to-Postfix Conversion and Postfix Evaluation.
