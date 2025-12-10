package storage;

import model.Attendance;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceStorage {
    private static final String FILE = "attendance.txt";

    public static List<Attendance> loadAll() {
        List<Attendance> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p.length < 3) continue;
                try {
                    int id = Integer.parseInt(p[0]);
                    list.add(new Attendance(id, p[1], p[2]));
                } catch (NumberFormatException ex) { }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static void add(Attendance a) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(a.studentID + "|" + a.date + "|" + a.status);
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void deleteByStudentId(int id) {
        List<Attendance> list = loadAll();
        list.removeIf(a -> a.studentID == id);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Attendance a : list) {
                bw.write(a.studentID + "|" + a.date + "|" + a.status);
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}
