import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentSorter {

    // Custom selection sort using a Comparator (no Collections/Arrays sort calls)
    public static void selectionSort(List<Student> students, Comparator<Student> comparator) {
        if (students == null || comparator == null) {
            throw new IllegalArgumentException("students and comparator must not be null");
        }

        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(students.get(j), students.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Student temp = students.get(i);
                students.set(i, students.get(minIndex));
                students.set(minIndex, temp);
            }
        }
    }

    private static void printStudents(String heading, List<Student> students) {
        System.out.println("=== " + heading + " ===");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(107, "Maya Patel", "12 Maple St, Trenton, NJ"));
        students.add(new Student(102, "Liam Chen", "45 Oak Ave, Newark, NJ"));
        students.add(new Student(110, "Sofia Alvarez", "88 Pine Rd, Camden, NJ"));
        students.add(new Student(101, "Noah Brooks", "301 Cedar Ln, Edison, NJ"));
        students.add(new Student(105, "Maya Patel", "74 Birch Ct, Princeton, NJ"));
        students.add(new Student(109, "Ethan Kim", "19 Elm Dr, Hoboken, NJ"));
        students.add(new Student(103, "Zoe Martin", "210 Walnut Way, Jersey City, NJ"));
        students.add(new Student(106, "Lucas Rossi", "55 Spruce Pl, Montclair, NJ"));
        students.add(new Student(104, "Amara Okafor", "902 River Rd, New Brunswick, NJ"));
        students.add(new Student(108, "Chloe Nguyen", "16 Lakeview Ter, Cherry Hill, NJ"));

        printStudents("Original List", students);

        ArrayList<Student> byName = new ArrayList<>(students);
        selectionSort(byName, new SortByNameComparator());
        printStudents("Sorted by Name (Selection Sort)", byName);

        ArrayList<Student> byRollNo = new ArrayList<>(students);
        selectionSort(byRollNo, new SortByRollNoComparator());
        printStudents("Sorted by Roll No (Selection Sort)", byRollNo);
    }
}