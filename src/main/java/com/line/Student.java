package com.line;


public class Student {

    private static int studentCount = 0;

    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    public static int getStudentCount(){
        return Student.studentCount;
    }
    public Student(final int id,final String name){
        this(id,name,0.0,0.0);
    }
    public Student(final int id,final String name , final double mathGrade,final double scienceGrade ){
        this.id = id;
        this.name = name;
        setMathGrade( mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public double getMathGrade(){
        return this.mathGrade;
    }

    public double getScienceGrade(){
        return this.scienceGrade;
    }

    public void setMathGrade(final double mathGrade){
        if(mathGrade < 0 || mathGrade > 100){
            System.out.println("Invalid Grade\nthe grade range must be between 0 to 100");
            return;
        }
        this.mathGrade = mathGrade;
    }
    public void setScienceGrade(final double scienceGrade){
        if(scienceGrade < 0 || scienceGrade > 100){
            System.out.println("Invalid grade\nthe grade range must be between 0 to 100");
            return;
        }
        this.scienceGrade = scienceGrade;
    }

    public double getAverage(){
        return (this.mathGrade + this.scienceGrade) / 2;
    }
    public String getStatus(){
        return getAverage() >= 60 ? "Pass" : "Fail";
    }

    public void displayInfo(){
        System.out.println(
                "id: " + this.id
                + " -name: " + name + " -math grade: " + mathGrade
                        + " -science grade: " + scienceGrade + " -average: " + getAverage()
                        + " -status: " + getStatus());
    }



}
