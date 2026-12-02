package com.line;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static boolean checkNotUniqueId(final Student[] students, final int noEnteredStudents, final int id){
        for(int i=0; i < noEnteredStudents; i++){
            if(students[i].getId() == id){
                return true;
            }
        }
        return false;
    }
    public static void printMenu(){
        System.out.println("-----------------------");
        System.out.println("1. Display all");
        System.out.println("2. Search By id");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("0. Exit");
    }
    public static void printAll(final Student[] students){
        if(students.length == 0){
            System.out.println(Student.getStudentCount());
            System.out.println("there is no student");
            return;
        }
        System.out.println("total number of student: " + Student.getStudentCount());
        for(Student student:students){
            System.out.println("-----------student------------");
            student.displayInfo();
            System.out.println("---------------");
        }
    }
    public static int searchStudentById(final Student[] students , final int id){
        for(int i=0 ; i< students.length ; i++){
            if(students[i].getId() == id){
                return i;
            }
        }
        return -1;
    }
    public static int getHighestAvg(final Student[] students){
        int index = 0;
        double maxAvg = students[0].getAverage();
        for(int i=1; i < students.length ; i++) {
            if(students[i].getAverage() > maxAvg){
                index = i;
            }
        }
        return index;
    }
    public static void printPassedStudents(final Student[] students){
        boolean flag = true;
        for (Student student : students) {
            if (student.getAverage() >= 60) {
                student.displayInfo();
                flag = false;
            }
        }
        if(flag){
            System.out.println("No students passed");
        }
    }
    public static void printNumberOfPassedAndFailed(final Student[] students){
        int noPassed = 0,noFailed = 0;
        for(Student student:students){
            if(student.getStatus().equals("Pass")){
                noPassed++;
            }else{
                noFailed++;
            }
        }
        System.out.println("Number of passed students: " + noPassed);
        System.out.println("Number of failed students: " + noFailed);
    }
     static void main() {
        Scanner scan = new Scanner(System.in);

        int noStudent;

        do {
            System.out.print("Enter number of students: ");
            noStudent = scan.nextInt();
            if(noStudent <=0 ){
                System.out.println("Invalid number of student\nThe number must be > zero");
            }
        }while (noStudent <= 0);
        final Student[] students = new Student[noStudent];
        for(int i=0 ; i < noStudent; i++){
            System.out.println("Enter the student info for student["+i+"]:-");
            int id;
            boolean notUniqueId;
            do {
                System.out.print("Enter the student of [" + i + "] id: ");
                id = scan.nextInt();
                scan.nextLine();
                if(checkNotUniqueId(students,i,id)){
                    notUniqueId = true;
                    System.out.println("invalid input\nId must be unique");
                }else{
                    notUniqueId = false;
                }
            }while (notUniqueId);
            System.out.print("Enter the student of ["+i + "] name: ");
            String name = scan.nextLine();
            double mathGrade;
            do{
                System.out.print("Enter the student of [" + i + "] math grade: ");
                mathGrade = scan.nextDouble();
                scan.nextLine();
                if( mathGrade < 0 || mathGrade > 100){
                    System.out.println("Invalid math grade\nThe allowed range between 0 to 100");
                }
            }while (mathGrade < 0 || mathGrade > 100);

            double scienceGrade ;
            do{
                System.out.print("Enter the student of ["+i + "] science grade: ");
                scienceGrade = scan.nextDouble();
                scan.nextLine();
                if( scienceGrade < 0 || scienceGrade > 100){
                    System.out.println("Invalid science grade\nThe allowed range between 0 to 100");
                }

            }while (scienceGrade < 0 || scienceGrade > 100);

            students[i] = new Student(id,name,mathGrade,scienceGrade);
        }

        System.out.println();
        byte option;
        do{
            printMenu();
            System.out.print("Enter the option: ");
            option = scan.nextByte();
            scan.nextLine();
            switch (option){
                case 1:
                    printAll(students);
                    break;
                case 2:
                    System.out.print("Enter the student id to search about: ");
                    int id = scan.nextInt();
                    scan.nextLine();
                    int index = searchStudentById(students,id);
                    if(index >= 0){
                        students[index].displayInfo();
                    }else{
                        System.out.println("Student not found");
                    }
                    break;
                case 3:
                    System.out.print("Enter student id to update its grade: ");
                    int studentId = scan.nextInt();
                    scan.nextLine();
                    int studentIndex = searchStudentById(students,studentId);
                    if(studentIndex >= 0){
                        System.out.println("Student found !! -> (" +students[studentIndex].getName() + ") " );
                        System.out.print("Enter math grade to update: ");
                        students[studentIndex].setMathGrade(scan.nextDouble());
                        scan.nextLine();
                        System.out.print("Enter science grade to update: ");
                        students[studentIndex].setScienceGrade(scan.nextDouble());
                        scan.nextLine();
                    }else{
                        System.out.println("student not found");
                    }
                    break;
                case 4:
                    students[getHighestAvg(students)].displayInfo();
                    break;
                case 5:
                    printPassedStudents(students);
                    break;
                case 6:
                    printNumberOfPassedAndFailed(students);
                    break;
                case 0:
                    System.out.println("Thanks for using our system\nGoodBye");
                    break;
                default:
                    System.out.println("Invalid option\nEnter the option from 0 to 6");
            }

        }while (option != 0);


    }
}
