package storage;

import model.Parent;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ParentStorage {
    private static final String FILE = "parents.txt";

    public static List<Parent> loadAll() {
        List<Parent> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                if (p.length < 2) continue;
                try {
                    int id = Integer.parseInt(p[0]);
                    list.add(new Parent(id, p[1]));
                } catch (NumberFormatException ex) { }
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static void add(Parent p) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(p.childID + "|" + p.password);
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static Parent findByChildId(int id) {
        for (Parent p : loadAll()) if (p.childID == id) return p;
        return null;
    }

    public static void deleteByChildId(int id) {
        List<Parent> list = loadAll();
        list.removeIf(p -> p.childID == id);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Parent p : list) {
                bw.write(p.childID + "|" + p.password);
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}
