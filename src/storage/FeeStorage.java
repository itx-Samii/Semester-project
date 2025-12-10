package storage;

import model.Fee;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FeeStorage {
    private static final String FILE = "fees.txt";

    public static List<Fee> loadAll() {
        List<Fee> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p.length < 5) continue;
                try {
                    int id = Integer.parseInt(p[0]);
                    float amt = Float.parseFloat(p[3]);
                    list.add(new Fee(id, p[1], p[2], amt, p[4]));
                } catch (NumberFormatException ex) { }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static void add(Fee fobj) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(fobj.studentID + "|" + fobj.name + "|" + fobj.className + "|" + fobj.amount + "|" + fobj.status);
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    // --- NEW METHOD: Update Status ---
    public static boolean updateStatus(int studentId, String newStatus) {
        List<Fee> list = loadAll();
        boolean found = false;

        // Update the status in memory
        for (Fee f : list) {
            if (f.studentID == studentId) {
                f.status = newStatus;
                found = true;
            }
        }

        // If found, rewrite the whole file
        if (found) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
                for (Fee fobj : list) {
                    bw.write(fobj.studentID + "|" + fobj.name + "|" + fobj.className + "|" + fobj.amount + "|" + fobj.status);
                    bw.newLine();
                }
            } catch (IOException e) { e.printStackTrace(); }
        }
        return found;
    }

    public static void deleteByStudentId(int id) {
        List<Fee> list = loadAll();
        list.removeIf(f -> f.studentID == id);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Fee fobj : list) {
                bw.write(fobj.studentID + "|" + fobj.name + "|" + fobj.className + "|" + fobj.amount + "|" + fobj.status);
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}