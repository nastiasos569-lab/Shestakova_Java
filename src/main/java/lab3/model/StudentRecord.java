package lab3.model;

import lab3.io.Input;

public class StudentRecord {

    private String name;
    private int grade;

    public StudentRecord() {
        this.name = "";
        this.grade = 0;
    }

    public StudentRecord(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " - " + grade;
    }

    public boolean isBetterThan(StudentRecord other) {
        return this.grade > other.grade;
    }

    public static StudentRecord[] readStudentsFromConsole(int count) {
        StudentRecord[] students = new StudentRecord[count];
        for (int i = 0; i < count; i++) {
            String name = Input.readString("Enter name of student " + (i+1) + ": ");
            int grade = Input.readInt("Enter grade: ");
            students[i] = new StudentRecord(name, grade);
        }
        return students;
    }


    public static StudentRecord findBestStudent(StudentRecord[] students) {
        if (students.length == 0) return null;
        StudentRecord best = students[0];
        for (StudentRecord s : students) {
            if (s.isBetterThan(best)) {
                best = s;
            }
        }
        return best;
    }
}