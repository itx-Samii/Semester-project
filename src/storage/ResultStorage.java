package storage;

import model.Result;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ResultStorage {
    private static final String FILE = "results.txt";

    public static List<Result> loadAll() {
        List<Result> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p.length < 6) continue;
                try {
                    int id = Integer.parseInt(p[0]);
                    float obtained = Float.parseFloat(p[2]);
                    float total = Float.parseFloat(p[3]);
                    float percentage = Float.parseFloat(p[4]);
                    char grade = p[5].isEmpty() ? 'F' : p[5].charAt(0);
                    list.add(new Result(id, p[1], obtained, total, percentage, grade));
                } catch (NumberFormatException ex) { }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static void add(Result r) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(r.studentID + "|" + r.name + "|" + r.obtained + "|" + r.total + "|" + r.percentage + "|" + r.grade);
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void deleteByStudentId(int id) {
        List<Result> list = loadAll();
        list.removeIf(r -> r.studentID == id);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Result r : list) {
                bw.write(r.studentID + "|" + r.name + "|" + r.obtained + "|" + r.total + "|" + r.percentage + "|" + r.grade);
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}
