package storage;

import model.Teacher;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherStorage {
    private static final String FILE = "teachers.txt";

    public static List<Teacher> loadAll() {
        List<Teacher> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p.length < 4) continue;
                try {
                    int id = Integer.parseInt(p[0]);
                    list.add(new Teacher(id, p[1], p[2], p[3]));
                } catch (NumberFormatException ex) { }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static void add(Teacher t) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(t.id + "|" + t.name + "|" + t.password + "|" + t.assignedClass);
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static Teacher findById(int id) {
        for (Teacher t : loadAll()) if (t.id == id) return t;
        return null;
    }
}
