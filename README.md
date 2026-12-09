ATTENDRA (C-Sync)

Final-Term Project for Data Structures and Algorithms (DSA)
Section: K23 - Group 8
Members:
- Bernard Longakit
- Michelle Eufemio

About the Project
ATTENDRA (C-Sync) is a Java console program for tracking student attendance, schedules, tasks, and study materials. It has separate menus for students, teachers, and office staff.

Features
- Student QR attendance check-in
- Class schedule viewing and searching
- Task management and deadline reminders
- PDF study material upload and reviewer generation
- Practice quizzes, score checking, and weak topic tracking

Data Structures Used
- HashMap: Used to find users by their ID during login.
- Queue (LinkedList): Used to record student attendance in order.
- PriorityQueue: Used to sort task reminders by the earliest deadline.
- CustomResizableArray: Custom dynamic array built to store text extracted from uploaded PDF files.
- ArrayList: Used to store lists of users, schedules, tasks, quiz questions, and results.

How to Run
1. Make sure Java (JDK 11 or newer) is installed on your computer.
2. Download the `dsa.java` file.
3. Open your terminal or command prompt inside the folder where `dsa.java` is saved.
4. Compile and run the file using these commands:

javac dsa.java
java dsa

Sample Accounts for Testing
- Student 1: 2026001 (Bernard)
- Student 2: 2026002 (Michelle)
- Teacher: T001
- Office Staff: S001

Default room QR code for attendance: CIT2026
