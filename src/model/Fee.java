package model;

public class Fee {
    public int studentID;
    public String name;
    public String className;
    public float amount;
    public String status; // Paid/Unpaid

    public Fee(int studentID, String name, String className, float amount, String status) {
        this.studentID = studentID;
        this.name = name;
        this.className = className;
        this.amount = amount;
        this.status = status;
    }
}
