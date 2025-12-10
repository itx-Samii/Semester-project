package model;

public class Teacher {
    public int id;
    public String name;
    public String password;
    public String assignedClass;

    public Teacher(int id, String name, String password, String assignedClass) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.assignedClass = assignedClass;
    }
}
