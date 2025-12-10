package storage;

import model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentStorage {
    private static final String FILE = "students.txt";

    public static List<Student> loadAll() {
        List<Student> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length < 4) continue;
                try {
                    int id = Integer.parseInt(parts[0]);
                    list.add(new Student(id, parts[1], parts[2], parts[3]));
                } catch (NumberFormatException ex) { }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void saveAll(List<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Student s : students) {
                bw.write(s.id + "|" + s.name + "|" + s.className + "|" + s.password);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void add(Student s) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(s.id + "|" + s.name + "|" + s.className + "|" + s.password);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Student findById(int id) {
        for (Student s : loadAll()) if (s.id == id) return s;
        return null;
    }

    public static void deleteById(int id) {
        List<Student> list = loadAll();
        list.removeIf(s -> s.id == id);
        saveAll(list);
    }
}
