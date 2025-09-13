package com.example.intro_to_web;

public class Student {
    private String Name;
    private String Roll;
    public Student(String string, int i) {
        //TODO Auto-generated constructor stub
    }
    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }
    public String getRoll() {
        return Roll;
    }
    public void setRoll(String roll) {
        Roll = roll;
    }
    public Student(String name, String roll) {
        Name = name;
        Roll = roll;
    }
    
}
