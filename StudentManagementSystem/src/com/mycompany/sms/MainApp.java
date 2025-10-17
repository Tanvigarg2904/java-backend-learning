
package com.mycompany.sms;

import com.mycompany.sms.dao.StudentDao;
import com.mycompany.sms.model.Student;
import java.util.List;
import java.util.Scanner;


public class MainApp {
    private static StudentDao dao = new StudentDao();
    private static Scanner sc = new Scanner(System.in);

    
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("WELCOME TO STUDENT MANAGEMENT SYSTEM");
        System.out.println("======================================");
        int choice;
        do{
          displaymenu();
          choice = sc.nextInt();
          sc.nextLine();
          choice(choice);
        
        
    } while(choice!=6);
        
    
}
    
    private static void displaymenu(){
        
        System.out.println("\n ---- MENU ----- ");
        System.out.println("1. ADD STUDENTS");
        System.out.println("2. vIEW ALL");
        System.out.println("3. SEARCH STUDENT BY ID");
        System.out.println("4. UPDATE STUDENT");
        System.out.println("5. DELETE STUDENT");
        System.out.println("6. EXIT");
    }
    
    private static void choice(int choice){
        switch(choice){
            case 1 : addStudent();
                break;
                case 2: viewAll();
                break;
                case 3 : searchStudent();
                break;
                case 4 : updateStudent();
                break;
                case 5 : deleteStudent();
                break;
                case 6 : 
                    System.out.println("\n Goodbye! Connection Failed");
                    break;
                default: 
                    System.out.println("INVALID INPUT");
        }
        
        
    }
    
    private static void addStudent(){
        System.out.println("\n ---- ADD STUDENT ----");
        System.out.println("Enter the id of student : ");
        int id = sc.nextInt();
        System.out.println("Enter the name of student : ");
        String name = sc.nextLine();
        System.out.println("Enter the course of student : ");
        String course = sc.nextLine();
        System.out.println("Enter the city of student : ");
        String city = sc.nextLine();
        System.out.println("Enter the fee of student : ");
        float fees = sc.nextFloat();
        sc.nextLine();
        Student s = new Student(id, name,course,city,fees);
        if(dao.addStudents(s)){
            System.out.println("[SUCCESS] Student "+ name + " added .");
        }
        else{
            System.out.println("[FAILURE] Could not add student (DB error)");
        
        
    }
        System.out.println("----------------------------------------------");
        
    }
    
    
    private static void viewAll(){
        System.out.println("\n ---- ALL STUDNTS ----");
        List<Student> students = dao.getAllStudents();
        if(students.isEmpty()){
            System.out.println("NO RECORD FOUND");
            
        }else{
            System.out.println(students);
        }
        System.out.println("----------------------------------------------");
        
        
}
    
    private static void searchStudent(){
        System.out.println("\n ----- SEARCH STUDENT BY ID ------");
        System.out.println("Enter the id : ");
        int id = sc.nextInt();
        sc.nextLine();
        Student s = dao.getStudentById(id);
        if(s == null){

    System.out.println("[STUDENT NOT FOUND]");
   
} 
        else{
    System.out.println("[STUDENT FOUND]");
    System.out.println(s);
}
        System.out.println("----------------------------------------------");
        
    }
    
    private static void updateStudent(){
    System.out.println("\n ---- UPDATE STUDNT----");
    System.out.println("Enter the id of student : ");
    int id = sc.nextInt();
    Student existing = dao.getStudentById(id);
    if(existing == null){
        System.out.println("[NOT FOUND] cannot update. Student id "+id+" not found .");
        return;
    }
    System.out.println("\n ----- UPDATING "+existing.getName()+". -----");
    System.out.println("Enter the new name to be entered:");
    String newName = sc.nextLine();
    sc.nextLine();
    System.out.println("Enter the new course to be entered:");
    String newCourse = sc.nextLine();
    sc.nextLine();
    System.out.println("Enter the new city to be entered:");
    String newcity = sc.nextLine();
    System.out.println("Enter the new fees to be entered:");
    float newfees = sc.nextFloat();
    
    existing.setName(newName);
    existing.setCourse(newCourse);
    existing.setCity(newcity);
    existing.setFees(newfees);
    if(dao.UpdateStudent(existing)){
        System.out.println("[SUCCESS] student updated successfully");
    }
    else{
        System.out.println("[FAILURE] update failed");
    
   }
    System.out.println("----------------------------------------------");
    
    
}
    
    private static void deleteStudent(){
        System.out.println("Enter the id of studnt to be deleted : ");
        int id = sc.nextInt();
        sc.nextLine();
        if(dao.deleteStudent(id)){
            System.out.println("[SUCCESS] student deleted successfully");
    }
    else{
        System.out.println("[FAILURE] deletion  failed");
    
   }
        System.out.println("----------------------------------------------");
        
}
}

    
