import java.util.*;

class StudentColection {
    private Student[] studentArray = {
        new Student("PR24110001", "20051", "Nimal", 110, 65, 23),
        new Student("PR24110002", "20052", "Amal", 110, 45, 89),
        new Student("PR24110003", "20053", "Nisal", 110, 95, 19),
        new Student("PR24110004", "20054", "Rasal", 110, 47, 82),
    };

    private void extendsArray() {
        Student[] tempStudentArray = new Student[studentArray.length + 1];
        for (int i = 0; i < studentArray.length; i++) {
            tempStudentArray[i] = studentArray[i];
        }
        studentArray = tempStudentArray;
    }

    public Student[] toStudentArray() {
        Student[] tempStudentArray = new Student[studentArray.length];
        for (int i = 0; i < studentArray.length; i++) {
            tempStudentArray[i] = studentArray[i];
        }
        return tempStudentArray;
    }

    public int size() {
        return studentArray.length;
    }

    public Student searchStudent(String id) {
        for (Student s1 : studentArray) {
            if (s1.getId().equalsIgnoreCase(id)) {
                return s1;
            }
        }
        return null;
    }

    public int indexOf(String id) {
        for (int i = 0; i < studentArray.length; i++) {
            if (studentArray[i].getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    public int indexOfNic(String nic) {
        for (int i = 0; i < studentArray.length; i++) {
            if (studentArray[i].getNic().equalsIgnoreCase(nic)) {
                return i;
            }
        }
        return -1;
    }

    public void addStudent(Student student) {
        extendsArray();
        studentArray[studentArray.length - 1] = student;
    }

    public void updateStudent(Student student) {
        int index = indexOf(student.getId());
        studentArray[index] = student;
    }

    public boolean deleteStudent(String id) {
        int index = indexOf(id);
        if (index == -1) return false;
        for (int i = index; i < studentArray.length - 1; i++) {
            studentArray[i] = studentArray[i + 1];
        }
        Student[] tempStudentArray = new Student[studentArray.length - 1];
        for (int i = 0; i < tempStudentArray.length; i++) {
            tempStudentArray[i] = studentArray[i];
        }
        studentArray = tempStudentArray;
        return true;
    }
}
