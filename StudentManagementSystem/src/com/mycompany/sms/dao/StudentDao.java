package com.mycompany.sms.dao;
import com.mycompany.sms.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class StudentDao {
    
    private static final String JDBC_driver = "com.mysql.cj.jdbc.Driver";
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/student_info";
    private static final String Username = "root";
    private static final String Password = "Tanvigarg2904@";
    static{
        try{
            Class.forName(JDBC_driver);
        } catch (ClassNotFoundException ex) {
            System.out.println("CLASS NOT FOUND");
        }
    }
    private static final String Insert_sql = "Insert into Information(id, name, course,city,fee) VALUES(?,?,?,?,?)";
    private static final String Select_sql = "Select * from Information";
    private static final String Update_sql = "UPDATE Information SET name = ?, course = ?, city = ?, fee = ? where id = ?";
     private static final String Delete_sql = "DELETE * FROM Information where id = ?";
     private static final String Select_by_id = "SELECT * FROM Information where id = ?";
     
     public Connection getConnection() throws SQLException{
         return DriverManager.getConnection(JDBC_URL, Username, Password);
         
    
    
     } 
     public boolean addStudents(Student s) {
         try(Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(Insert_sql)){
             ps.setInt(1,s.getId());
             ps.setString(2,s.getName());
             ps.setString(3, s.getCourse());
             ps.setString(4, s.getCity());
             ps.setFloat(5,s.getFees());
             int result = ps.executeUpdate();
             return result >0;
         }
         catch(SQLException e){
             e.printStackTrace();
             return false;
         
             }
        }
     
     
     public List<Student> getAllStudents(){
         List<Student> s = new ArrayList<>();
          try(Connection conn = getConnection();
             Statement stmt= conn.createStatement();
             ResultSet rs = stmt.executeQuery(Select_sql)){
              while(rs.next()){
                  Student student = new Student(
                  rs.getInt("id"),
                  rs.getString("name"),
                  rs.getString("course"),
                  rs.getString("city"),
                  rs.getFloat("fee"));
                  s.add(student);
              }
          } catch (SQLException ex) {
           ex.printStackTrace();
        }
                  
         
    return s;   
     }
     
     
     
     public Student getStudentById(int id){
         try(Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(Select_by_id)){
             ps.setInt(1, id);
             try(ResultSet rs = ps.executeQuery()){
                 if(rs.next()){
                     return new Student(
                              rs.getInt("id"),
                  rs.getString("name"),
                  rs.getString("course"),
                  rs.getString("city"),
                  rs.getFloat("fee")
                     );
                 
             }
             }
             
         }
        
             
         catch (SQLException ex) {
            ex.printStackTrace();
        }
         return null;
         }
     
     
     
     public boolean UpdateStudent(Student s){
         try(Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(Update_sql)){
             ps.setString(1, s.getName());
             ps.setString(2, s.getCourse());
             ps.setString(3, s.getCity());
             ps.setFloat(4, s.getFees());
             ps.setInt(5, s.getId());
             int result = ps.executeUpdate();
             return result > 0;
             
         } catch (SQLException ex) {
            ex.printStackTrace();
         }
         return false;
         
     }
     
     
     
     
     public boolean deleteStudent(int id){
         try(Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(Delete_sql)){
             ps.setInt(1, id);
             int result = ps.executeUpdate();
             return result > 0;
             
         } catch (SQLException ex) {
           ex.printStackTrace();
        }
         return false;
         
     }
     }
         

     
     
     
