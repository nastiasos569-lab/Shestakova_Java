package lab3.tasks;

import lab3.config.Variant25Config;
import lab3.model.StudentRecord;

public class JaggedArrayTask {

    private StudentRecord[] students;

    public JaggedArrayTask() {
        students = new StudentRecord[Variant25Config.STUDENTS_COUNT];
    }

    public void fillArray() {
        for (int i = 0; i < Variant25Config.STUDENTS_COUNT; i++) {
            String name = "Student_" + "25" + "_" + i;
            int grade = Variant25Config.GRADE_BASE + (i % 5);
            students[i] = new StudentRecord(name, grade);
        }
    }

    public void printArray() {
        for (StudentRecord student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    public StudentRecord findMaxGradeStudent() {
        if (students.length == 0) return null;

        StudentRecord maxStudent = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getGrade() > maxStudent.getGrade()) {
                maxStudent = students[i];
            }
        }
        return maxStudent;
    }

    public void executeTask() {
        fillArray();
        System.out.println("Students array:");
        printArray();

        StudentRecord topStudent = findMaxGradeStudent();
        System.out.println("Student with maximum grade:");
        System.out.println(topStudent);
    }
}