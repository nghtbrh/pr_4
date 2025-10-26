package university.university;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class Journal {
    protected Map<Student, List<Integer>> records = new HashMap<>();

    public void addRecord(Student s, int grade) {
        records.putIfAbsent(s, new ArrayList<>());
        records.get(s).add(grade);
    }

    @Override
    public String toString() {
        return "Journal{записів: " + records.size() + "}";
    }
}

