package model;

public class Message {
    public String sender;
    public String content;
    public String reply;

    public Message(String sender, String content, String reply) {
        this.sender = sender;
        this.content = content;
        this.reply = reply;
    }
}
