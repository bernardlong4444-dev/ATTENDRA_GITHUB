import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JFileChooser;

public class dsa {

    static Scanner input = new Scanner(System.in);

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Schedule> schedules = new ArrayList<>();
    static ArrayList<Task> tasks = new ArrayList<>();
    static ArrayList<Attendance> attendanceRecords = new ArrayList<>();
    static ArrayList<Question> questions = new ArrayList<>();
    static ArrayList<QuizResult> quizResults = new ArrayList<>();

    static HashMap<String, User> userMap = new HashMap<>();

    static Queue<Attendance> attendanceQueue = new LinkedList<>();

    static PriorityQueue<Task> reminderQueue =
            new PriorityQueue<>(Comparator.comparing(Task::getDeadline));

    static CustomResizableArray<String> studyMaterials =
            new CustomResizableArray<>();

    public static void main(String[] args) {

        loadSampleData();

        while (true) {

            System.out.println("\n======================================");
            System.out.println("              C-SYNC");
            System.out.println(" Integrated Academic Tracking and");
            System.out.println("     Study Support System");
            System.out.println("======================================");

            System.out.println("1. Login");
            System.out.println("2. Exit");

            System.out.print("Choose: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {

                login();

            } else if (choice.equals("2")) {

                System.out.println("Thank you for using C-Sync.");
                break;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }


    // SAMPLE DATA
    static void loadSampleData() {

        addUser(new User(
                "2026001",
                "Bernard",
                "student"));

        addUser(new User(
                "2026002",
                "Michelle",
                "student"));

        addUser(new User(
                "T001",
                "Teacher",
                "teacher"));

        addUser(new User(
                "S001",
                "Office Staff",
                "staff"));

        schedules.add(new Schedule(
                "Data Structures",
                "Monday",
                "8:00 AM"));

        schedules.add(new Schedule(
                "Human Computer Interaction",
                "Tuesday",
                "10:00 AM"));

        addTask(new Task(
                "Submit DSA Research",
                "2026-09-20",
                "High"));

        addTask(new Task(
                "Study for Quiz",
                "2026-09-18",
                "Medium"));

        questions.add(new Question(
                "What is an ArrayList?",
                "A dynamic collection in Java",
                "Data Structures"));

        questions.add(new Question(
                "What data structure stores key-value pairs?",
                "HashMap",
                "Data Structures"));

        questions.add(new Question(
                "What principle does a Queue follow?",
                "FIFO",
                "Data Structures"));
    }


    // USER MANAGEMENT
    static void addUser(User user) {

        users.add(user);
        userMap.put(user.getId(), user);
    }

    static void login() {

        System.out.print("\nEnter User ID: ");
        String id = input.nextLine();

        User user = userMap.get(id);

        if (user == null) {

            System.out.println("User not found.");
            return;
        }

        System.out.println("\nLogin successful.");
        System.out.println("Welcome, " + user.getName());

        if (user.getRole().equals("student")) {

            studentMenu(user);

        } else if (user.getRole().equals("teacher")) {

            teacherMenu(user);

        } else if (user.getRole().equals("staff")) {

            staffMenu(user);
        }
    }


    // STUDENT MENU
    static void studentMenu(User student) {

        while (true) {

            System.out.println("\n========== STUDENT DASHBOARD ==========");

            System.out.println("1. QR Attendance");
            System.out.println("2. View Schedule");
            System.out.println("3. Manage Tasks");
            System.out.println("4. View Reminders");
            System.out.println("5. Upload PDF / Study Material");
            System.out.println("6. View Automatic Reviewer");
            System.out.println("7. Practice Quiz");
            System.out.println("8. Quiz Results");
            System.out.println("9. Weak Topic Tracking");
            System.out.println("10. Search Schedule");
            System.out.println("11. Sort Tasks");
            System.out.println("12. Logout");

            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    studentAttendance(student);
                    break;

                case "2":
                    displaySchedules();
                    break;

                case "3":
                    taskMenu();
                    break;

                case "4":
                    displayReminders();
                    break;

                case "5":
                    uploadStudyMaterial();
                    break;

                case "6":
                    displayReviewer();
                    break;

                case "7":
                    practiceQuiz(student);
                    break;

                case "8":
                    displayQuizResults(student);
                    break;

                case "9":
                    displayWeakTopics(student);
                    break;

                case "10":
                    searchSchedule();
                    break;

                case "11":
                    sortTasks();
                    break;

                case "12":
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    // TEACHER MENU
    static void teacherMenu(User teacher) {
        while (true) {

            System.out.println("\n========== TEACHER DASHBOARD ==========");

            System.out.println("1. Generate QR Attendance");
            System.out.println("2. View Attendance Records");
            System.out.println("3. Manage Schedule");
            System.out.println("4. Manage Deadlines");
            System.out.println("5. Create Quiz Question");
            System.out.println("6. View Quiz Questions");
            System.out.println("7. View Quiz Results");
            System.out.println("8. Logout");

            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    generateQR();
                    break;

                case "2":
                    displayAttendanceRecords();
                    break;

                case "3":
                    addSchedule();
                    break;

                case "4":
                    addTaskFromTeacher();
                    break;

                case "5":
                    createQuestion();
                    break;

                case "6":
                    displayQuestions();
                    break;

                case "7":
                    displayAllQuizResults();
                    break;

                case "8":
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    // STAFF MENU
    static void staffMenu(User staff) {

        while (true) {

            System.out.println("\n========== OFFICE STAFF DASHBOARD ==========");

            System.out.println("1. Attendance Records");
            System.out.println("2. School Schedules");
            System.out.println("3. School Events");
            System.out.println("4. Logout");

            System.out.print("Choose: ");
            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    displayAttendanceRecords();
                    break;

                case "2":
                    displaySchedules();
                    break;

                case "3":
                    System.out.println("\nSchool Events:");
                    System.out.println("CIT Academic Activities");
                    System.out.println("Department Meeting");
                    break;

                case "4":
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    // ATTENDANCE
    static void studentAttendance(User student) {

        System.out.println("\n========== QR ATTENDANCE ==========");

        System.out.print("Enter room QR code: ");
        String qr = input.nextLine();

        if (qr.equalsIgnoreCase("CIT2026")) {

            Attendance record = new Attendance(
                    student.getId(),
                    student.getName(),
                    "Present");

            attendanceRecords.add(record);
            attendanceQueue.offer(record);

            System.out.println("QR code accepted.");
            System.out.println("Attendance recorded as PRESENT.");

        } else {

            System.out.println("Invalid QR code.");
        }
    }

    static void generateQR() {

        System.out.println("\n========== QR GENERATOR ==========");
        System.out.println("Today's QR Code: CIT2026");
        System.out.println("Students can use this code for attendance.");
    }

    static void displayAttendanceRecords() {

        System.out.println("\n========== ATTENDANCE RECORDS ==========");

        if (attendanceRecords.isEmpty()) {

            System.out.println("No attendance records.");

            return;
        }

        for (Attendance record : attendanceRecords) {

            System.out.println(
                    record.getStudentId()
                            + " | "
                            + record.getStudentName()
                            + " | "
                            + record.getStatus());
        }
    }


    // SCHEDULE
    static void addSchedule() {

        System.out.println("\n========== ADD SCHEDULE ==========");

        System.out.print("Subject: ");
        String subject = input.nextLine();

        System.out.print("Day: ");
        String day = input.nextLine();

        System.out.print("Time: ");
        String time = input.nextLine();

        schedules.add(new Schedule(
                subject,
                day,
                time));

        System.out.println("Schedule added.");
    }

    static void displaySchedules() {

        System.out.println("\n========== SCHEDULE ==========");

        for (Schedule schedule : schedules) {

            System.out.println(
                    schedule.getSubject()
                            + " | "
                            + schedule.getDay()
                            + " | "
                            + schedule.getTime());
        }
    }

    static void searchSchedule() {

        System.out.print("\nEnter subject to search: ");
        String subject = input.nextLine();

        boolean found = false;

        for (Schedule schedule : schedules) {

            if (schedule.getSubject()
                    .equalsIgnoreCase(subject)) {

                System.out.println(
                        "Found: "
                                + schedule.getSubject()
                                + " | "
                                + schedule.getDay()
                                + " | "
                                + schedule.getTime());

                found = true;
            }
        }

        if (!found) {

            System.out.println("Schedule not found.");
        }
    }


    // TASKS
    static void taskMenu() {

        while (true) {

            System.out.println("\n========== TASKS ==========");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Back");

            System.out.print("Choose: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {

                addTaskFromStudent();

            } else if (choice.equals("2")) {

                displayTasks();

            } else if (choice.equals("3")) {

                removeTask();

            } else if (choice.equals("4")) {

                return;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }

    static void addTaskFromStudent() {

        System.out.print("Task name: ");
        String name = input.nextLine();

        System.out.print("Deadline (YYYY-MM-DD): ");
        String deadline = input.nextLine();

        System.out.print("Priority: ");
        String priority = input.nextLine();

        addTask(new Task(
                name,
                deadline,
                priority));

        System.out.println("Task added.");
    }

    static void addTaskFromTeacher() {

        System.out.println("\n========== ADD DEADLINE ==========");

        System.out.print("Deadline name: ");
        String name = input.nextLine();

        System.out.print("Deadline date (YYYY-MM-DD): ");
        String deadline = input.nextLine();

        System.out.print("Priority: ");
        String priority = input.nextLine();

        addTask(new Task(
                name,
                deadline,
                priority));

        System.out.println("Deadline added.");
    }

    static void addTask(Task task) {

        tasks.add(task);
        reminderQueue.offer(task);
    }

    static void displayTasks() {

        System.out.println("\n========== TASK LIST ==========");

        if (tasks.isEmpty()) {

            System.out.println("No tasks.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {

            Task task = tasks.get(i);

            System.out.println(
                    (i + 1)
                            + ". "
                            + task.getName()
                            + " | Deadline: "
                            + task.getDeadline()
                            + " | Priority: "
                            + task.getPriority());
        }
    }

    static void removeTask() {

        displayTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Enter task number to remove: ");

        try {

            int number = Integer.parseInt(
                    input.nextLine());

            if (number >= 1 && number <= tasks.size()) {

                tasks.remove(number - 1);

                System.out.println("Task removed.");

            } else {

                System.out.println("Invalid task number.");
            }

        } catch (NumberFormatException e) {

            System.out.println("Please enter a number.");
        }
    }

    // ==============================
    // PRIORITY QUEUE REMINDERS
    // ==============================

    static void displayReminders() {

        System.out.println("\n========== REMINDERS ==========");

        if (reminderQueue.isEmpty()) {

            System.out.println("No reminders.");
            return;
        }

        PriorityQueue<Task> copy =
                new PriorityQueue<>(reminderQueue);

        while (!copy.isEmpty()) {

            Task task = copy.poll();

            System.out.println(
                    task.getName()
                            + " | Deadline: "
                            + task.getDeadline());
        }
    }


    // SORTING
    static void sortTasks() {

        tasks.sort(
                Comparator.comparing(
                        Task::getDeadline));

        System.out.println(
                "\nTasks sorted by deadline.");

        displayTasks();
    }


    // PDF / STUDY MATERIAL
    static void uploadStudyMaterial() {

        System.out.println("\n========== PDF UPLOAD ==========");
        System.out.println("Select a readable, text-based PDF file.");

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Learning Material PDF");

        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("PDF upload cancelled.");
            return;
        }

        File pdfFile = chooser.getSelectedFile();

        if (!pdfFile.getName().toLowerCase().endsWith(".pdf")) {
            System.out.println("Please select a PDF file.");
            return;
        }

        try {
            String extractedText = SimplePDFTextExtractor.extract(pdfFile);

            if (extractedText.isBlank()) {
                System.out.println("No readable text was found in the PDF.");
                System.out.println("Please use a readable, text-based PDF.");
                return;
            }

            studyMaterials.add(extractedText);

            System.out.println("PDF uploaded successfully.");
            System.out.println("Extracted " + extractedText.length() + " characters.");
            System.out.println("The material is now available for reviewer preparation.");

        } catch (Exception e) {
            System.out.println("Unable to process the PDF.");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    static void displayReviewer() {

        System.out.println("\n========== AUTOMATIC REVIEWER ==========");

        if (studyMaterials.size() == 0) {
            System.out.println("No study material uploaded.");
            return;
        }

        for (int i = 0; i < studyMaterials.size(); i++) {
            String material = studyMaterials.get(i);
            System.out.println("\nReviewer Material " + (i + 1) + ":");
            System.out.println(generateReviewer(material));
        }
    }

    static String generateReviewer(String material) {

        String cleaned = material
                .replaceAll("\\s+", " ")
                .replaceAll("(?i)\\b(page|pages)\\s+\\d+\\b", "")
                .trim();

        if (cleaned.isEmpty()) {
            return "No reviewer content available.";
        }

        String[] sentences = cleaned.split("(?<=[.!?])\\s+");
        StringBuilder reviewer = new StringBuilder();

        reviewer.append("KEY REVIEW POINTS\n");

        int count = 0;
        for (String sentence : sentences) {
            sentence = sentence.trim();
            if (sentence.length() < 25) {
                continue;
            }

            reviewer.append("- ").append(sentence);
            if (!sentence.endsWith(".") && !sentence.endsWith("!") && !sentence.endsWith("?")) {
                reviewer.append(".");
            }
            reviewer.append("\n");

            count++;
            if (count >= 15) {
                break;
            }
        }

        if (count == 0) {
            reviewer.append("- ").append(cleaned.substring(0, Math.min(cleaned.length(), 500)));
        }

        reviewer.append("\nNote: The reviewer is generated from the readable text extracted from the uploaded PDF.");
        return reviewer.toString();
    }

    // QUIZ
    static void practiceQuiz(User student) {

        System.out.println(
                "\n========== PRACTICE QUIZ ==========");

        if (questions.isEmpty()) {

            System.out.println(
                    "No quiz questions available.");

            return;
        }

        int score = 0;

        for (Question question : questions) {

            System.out.println(
                    "\nTopic: "
                            + question.getTopic());

            System.out.println(
                    question.getQuestion());

            System.out.print(
                    "Answer: ");

            String answer = input.nextLine();

            if (answer.equalsIgnoreCase(
                    question.getAnswer())) {

                score++;

                System.out.println(
                        "Correct.");

            } else {

                System.out.println(
                        "Incorrect.");

                System.out.println(
                        "Correct answer: "
                                + question.getAnswer());
            }
        }

        QuizResult result =
                new QuizResult(
                        student.getId(),
                        student.getName(),
                        score,
                        questions.size());

        quizResults.add(result);

        System.out.println(
                "\nQuiz finished.");

        System.out.println(
                "Score: "
                        + score
                        + "/"
                        + questions.size());

        if (score < questions.size()) {

            System.out.println(
                    "Weak topics should be reviewed.");
        }
    }

    static void createQuestion() {

        System.out.println(
                "\n========== CREATE QUESTION ==========");

        System.out.print("Question: ");
        String question = input.nextLine();

        System.out.print("Correct answer: ");
        String answer = input.nextLine();

        System.out.print("Topic: ");
        String topic = input.nextLine();

        questions.add(
                new Question(
                        question,
                        answer,
                        topic));

        System.out.println(
                "Question created.");
    }

    static void displayQuestions() {

        System.out.println(
                "\n========== QUIZ QUESTIONS ==========");

        for (Question question : questions) {

            System.out.println(
                    "Question: "
                            + question.getQuestion());

            System.out.println(
                    "Answer: "
                            + question.getAnswer());

            System.out.println(
                    "Topic: "
                            + question.getTopic());

            System.out.println();
        }
    }


    // QUIZ RESULTS
    static void displayQuizResults(User student) {

        System.out.println(
                "\n========== QUIZ RESULTS ==========");

        boolean found = false;

        for (QuizResult result : quizResults) {

            if (result.getStudentId()
                    .equals(student.getId())) {

                System.out.println(
                        result.getStudentName()
                                + " | Score: "
                                + result.getScore()
                                + "/"
                                + result.getTotal());

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No quiz results.");
        }
    }

    static void displayAllQuizResults() {

        System.out.println(
                "\n========== ALL QUIZ RESULTS ==========");

        if (quizResults.isEmpty()) {

            System.out.println(
                    "No quiz results.");

            return;
        }

        for (QuizResult result : quizResults) {

            System.out.println(
                    result.getStudentId()
                            + " | "
                            + result.getStudentName()
                            + " | "
                            + result.getScore()
                            + "/"
                            + result.getTotal());
        }
    }

    static void displayWeakTopics(User student) {

        System.out.println(
                "\n========== WEAK TOPICS ==========");

        boolean hasWeakTopic = false;

        for (QuizResult result : quizResults) {

            if (result.getStudentId()
                    .equals(student.getId())) {

                if (result.getScore()
                        < result.getTotal()) {

                    for (Question question : questions) {

                        System.out.println(
                                "- "
                                        + question.getTopic());

                        hasWeakTopic = true;
                    }

                    break;
                }
            }
        }

        if (!hasWeakTopic) {

            System.out.println(
                    "No weak topics recorded.");
        }
    }

    // SIMPLE PDF TEXT EXTRACTOR
    // Supports common text-based PDFs, including streams compressed with FlateDecode.
    // It is intentionally lightweight so the project can run without an external library.
    static class SimplePDFTextExtractor {

        public static String extract(File file) throws IOException {

            byte[] bytes = Files.readAllBytes(file.toPath());
            String raw = new String(bytes, StandardCharsets.ISO_8859_1);
            StringBuilder text = new StringBuilder();

            Pattern streamPattern = Pattern.compile(
                    "stream\\s*(.*?)\\s*endstream", Pattern.DOTALL);
            Matcher matcher = streamPattern.matcher(raw);

            while (matcher.find()) {
                String dictionaryAndBefore = raw.substring(Math.max(0, matcher.start() - 500), matcher.start());
                byte[] streamBytes = matcher.group(1).getBytes(StandardCharsets.ISO_8859_1);
                byte[] decoded = streamBytes;

                if (dictionaryAndBefore.contains("/FlateDecode")) {
                    byte[] inflated = inflate(streamBytes);
                    if (inflated != null) {
                        decoded = inflated;
                    }
                }

                String streamText = new String(decoded, StandardCharsets.ISO_8859_1);
                extractTextOperators(streamText, text);
            }

            // Fallback for very simple PDFs where readable text is visible outside streams.
            if (text.toString().isBlank()) {
                extractLiteralStrings(raw, text);
            }

            return normalize(text.toString());
        }

        private static void extractTextOperators(String content, StringBuilder out) {
            Pattern tj = Pattern.compile("\\((.*?)\\)\\s*Tj", Pattern.DOTALL);
            Matcher m = tj.matcher(content);
            while (m.find()) {
                out.append(unescapePDF(m.group(1))).append(' ');
            }

            Pattern quote = Pattern.compile("\\((.*?)\\)\\s*['\"]", Pattern.DOTALL);
            m = quote.matcher(content);
            while (m.find()) {
                out.append(unescapePDF(m.group(1))).append(' ');
            }

            Pattern array = Pattern.compile("\\[(.*?)\\]\\s*TJ", Pattern.DOTALL);
            m = array.matcher(content);
            while (m.find()) {
                Matcher strings = Pattern.compile("\\((.*?)\\)", Pattern.DOTALL).matcher(m.group(1));
                while (strings.find()) {
                    out.append(unescapePDF(strings.group(1)));
                }
                out.append(' ');
            }
        }

        private static void extractLiteralStrings(String raw, StringBuilder out) {
            Pattern p = Pattern.compile("\\(([^()]{3,500})\\)");
            Matcher m = p.matcher(raw);
            while (m.find()) {
                String value = unescapePDF(m.group(1));
                if (value.matches(".*[A-Za-z]{3,}.*")) {
                    out.append(value).append(' ');
                }
            }
        }

        private static byte[] inflate(byte[] data) {
            for (int offset = 0; offset < Math.min(data.length, 16); offset++) {
                try {
                    java.util.zip.Inflater inflater = new java.util.zip.Inflater();
                    inflater.setInput(data, offset, data.length - offset);
                    ByteArrayOutputStream output = new ByteArrayOutputStream();
                    byte[] buffer = new byte[4096];
                    while (!inflater.finished()) {
                        int count = inflater.inflate(buffer);
                        if (count == 0) {
                            if (inflater.needsInput() || inflater.needsDictionary()) break;
                        } else {
                            output.write(buffer, 0, count);
                        }
                    }
                    inflater.end();
                    if (output.size() > 0) return output.toByteArray();
                } catch (Exception ignored) {
                    // Try the next offset.
                }
            }
            return null;
        }

        private static String unescapePDF(String value) {
            return value
                    .replace("\\n", " ")
                    .replace("\\r", " ")
                    .replace("\\t", " ")
                    .replace("\\(", "(")
                    .replace("\\)", ")")
                    .replace("\\\\", "\\");
        }

        private static String normalize(String value) {
            return value
                    .replaceAll("[^\\x20-\\x7E\\r\\n\\t]", " ")
                    .replaceAll("[ \\t]+", " ")
                    .replaceAll("\\s{2,}", " ")
                    .trim();
        }
    }

    // USER CLASS
    static class User {

        private String id;
        private String name;
        private String role;

        public User(
                String id,
                String name,
                String role) {

            this.id = id;
            this.name = name;
            this.role = role;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getRole() {
            return role;
        }
    }


    // SCHEDULE CLASS
    static class Schedule {

        private String subject;
        private String day;
        private String time;

        public Schedule(
                String subject,
                String day,
                String time) {

            this.subject = subject;
            this.day = day;
            this.time = time;
        }

        public String getSubject() {
            return subject;
        }

        public String getDay() {
            return day;
        }

        public String getTime() {
            return time;
        }
    }


    // TASK CLASS
    static class Task {

        private String name;
        private String deadline;
        private String priority;

        public Task(
                String name,
                String deadline,
                String priority) {

            this.name = name;
            this.deadline = deadline;
            this.priority = priority;
        }

        public String getName() {
            return name;
        }

        public String getDeadline() {
            return deadline;
        }

        public String getPriority() {
            return priority;
        }
    }


    // ATTENDANCE CLASS
    static class Attendance {

        private String studentId;
        private String studentName;
        private String status;

        public Attendance(
                String studentId,
                String studentName,
                String status) {

            this.studentId = studentId;
            this.studentName = studentName;
            this.status = status;
        }

        public String getStudentId() {
            return studentId;
        }

        public String getStudentName() {
            return studentName;
        }

        public String getStatus() {
            return status;
        }
    }


    // QUESTION CLASS
    static class Question {

        private String question;
        private String answer;
        private String topic;

        public Question(
                String question,
                String answer,
                String topic) {

            this.question = question;
            this.answer = answer;
            this.topic = topic;
        }

        public String getQuestion() {
            return question;
        }

        public String getAnswer() {
            return answer;
        }

        public String getTopic() {
            return topic;
        }
    }


    // QUIZ RESULT CLASS
    static class QuizResult {

        private String studentId;
        private String studentName;
        private int score;
        private int total;

        public QuizResult(
                String studentId,
                String studentName,
                int score,
                int total) {

            this.studentId = studentId;
            this.studentName = studentName;
            this.score = score;
            this.total = total;
        }

        public String getStudentId() {
            return studentId;
        }

        public String getStudentName() {
            return studentName;
        }

        public int getScore() {
            return score;
        }

        public int getTotal() {
            return total;
        }
    }


    // CUSTOM RESIZABLE ARRAY
    static class CustomResizableArray<T> {

        private Object[] data;
        private int size;

        public CustomResizableArray() {

            data = new Object[2];
            size = 0;
        }

        public void add(T value) {

            if (size == data.length) {

                resize();
            }

            data[size] = value;
            size++;
        }

        private void resize() {

            Object[] newData =
                    new Object[data.length * 2];

            for (int i = 0;
                 i < data.length;
                 i++) {

                newData[i] = data[i];
            }

            data = newData;

            System.out.println(
                    "Custom array resized. "
                            + "New capacity: "
                            + data.length);
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {

            if (index < 0 || index >= size) {

                throw new IndexOutOfBoundsException();
            }

            return (T) data[index];
        }

        public int size() {

            return size;
        }

        public int capacity() {

            return data.length;
        }

        public void remove(int index) {

            if (index < 0 || index >= size) {

                throw new IndexOutOfBoundsException();
            }

            for (int i = index;
                 i < size - 1;
                 i++) {

                data[i] = data[i + 1];
            }

            data[size - 1] = null;
            size--;
        }
    }
}
