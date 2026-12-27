import java.util.Comparator;

public class SortByNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        int nameCompare = s1.getName().compareToIgnoreCase(s2.getName());
        if (nameCompare != 0) {
            return nameCompare;
        }
        return Integer.compare(s1.getRollno(), s2.getRollno());
    }
}

