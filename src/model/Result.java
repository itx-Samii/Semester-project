package model;

public class Result {
    public int studentID;
    public String name;
    public float obtained;
    public float total;
    public float percentage;
    public char grade;

    public Result(int studentID, String name, float obtained, float total, float percentage, char grade) {
        this.studentID = studentID;
        this.name = name;
        this.obtained = obtained;
        this.total = total;
        this.percentage = percentage;
        this.grade = grade;
    }
}
