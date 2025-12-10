package storage;

import model.Message;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MessageStorage {
    private static final String FILE = "messages.txt";

    public static List<Message> loadAll() {
        List<Message> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                String sender = p.length > 0 ? p[0] : "";
                String content = p.length > 1 ? p[1] : "";
                String reply = p.length > 2 ? p[2] : "Pending";
                list.add(new Message(sender, content, reply));
            }
        } catch (IOException e) { e.printStackTrace(); }
        return list;
    }

    public static void add(Message m) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(m.sender + "|" + m.content + "|" + (m.reply == null ? "Pending" : m.reply));
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void saveAll(List<Message> messages) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Message m : messages) {
                bw.write(m.sender + "|" + m.content + "|" + (m.reply == null ? "Pending" : m.reply));
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
}
