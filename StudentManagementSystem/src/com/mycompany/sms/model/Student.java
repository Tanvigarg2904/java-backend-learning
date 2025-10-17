
package com.mycompany.sms.model;


public class Student {
    private int id;
    private String name;
    private String course;
    private String city;
    private float fees;
    
    public Student(){
        
    }
    public Student(int id, String name, String course, String city, float fees){
        this.id = id;
        this.name =name;
        this.course = course;
        this.city = city;
        this.fees = fees;
    }
    
    public int getId(){
        return id;
        }
    public String getName(){
        return name;
    }
    public float getFees(){
        return fees;
    }
    public String getCourse(){
        return course;
    }
    public String getCity(){
        return city;
    }
    
    public void setId(int id){
        this.id = id;
}
    
    public void setName(String name){
        this.name = name;
}

    public void setCourse(String Course){
        this.course = course;
}
public void setCity(String city){
        this.city = city;
}
public void setFees(float fees){
        this.fees = fees;
}

    @Override
    public String toString(){
        return "Student [ID: "+id+" , Name : "+name+" , Course : "+course+" , City: "+city+", Fees : "+fees+"] ";
    }
    

    
    
}
