package model;

public class Attendance {
    public int studentID;
    public String date; // DD-MM-YYYY
    public String status; // P or A

    public Attendance(int studentID, String date, String status) {
        this.studentID = studentID;
        this.date = date;
        this.status = status;
    }
}
