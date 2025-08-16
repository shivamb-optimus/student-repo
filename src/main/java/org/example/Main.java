package org.example;

import java.sql.*;

public class Main {

    public static void main(String[] args) throws SQLException {

        StudentDAO studentDAO = new StudentDAO();


        /*Student s = studentDAO.getStudent(1);

        System.out.println(s);*/


        /*Student s2 = new Student(5, "Step", 75, "M");
        int rowsAffected = studentDAO.addStudent(s2);

        System.out.println("Row(s) affected " + rowsAffected);*/


        /*Student s3 = studentDAO.getStudent(4);
        s3.name = "Soph";
        s3.marks = 50;
        s3.gender = "F";
        int rowsAffected2 = studentDAO.updateStudent(s3, s3.rno);

        System.out.println("Row(s) affected " + rowsAffected2);*/


        /*int rowsAffected3 = studentDAO.deleteStudent(5);
        System.out.println("Row(s) affected " + rowsAffected3);*/

    }
}

class Student {
    public int rno;
    public String name;
    public int marks;
    public String gender;

    public Student() {
    }

    public  Student(int rno, String name, int marks, String gender) {
        this.rno = rno;
        this.name = name;
        this.marks = marks;
        this.gender = gender;
    }

    public String toString() {
        return String.format("Roll no is: %d, name is: %s, marks is %d, gender is %s", rno, name, marks, gender);
    }
}

class StudentDAO {

    String url = "jdbc:mysql://localhost:3306/practice";
    String uname = "root";
    String passwd = "minister";

    Connection con;

    public StudentDAO() throws SQLException {

        con = DriverManager.getConnection(url, uname, passwd);
    }

    public Student getStudent(int rno) throws SQLException {

        String query = "select * from student where rno = " + rno;
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        rs.next();
        Student s = new Student();
        s.rno = rs.getInt("rno");
        s.name = rs.getString("name");
        s.marks = rs.getInt("marks");
        s.gender = rs.getString("gender");

        return s;
    }

    public int addStudent(Student s) throws SQLException {

        String query = "insert into student values(?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, s.rno);
        pst.setString(2, s.name);
        pst.setInt(3, s.marks);
        pst.setString(4, s.gender);

        return pst.executeUpdate();
    }

    public int updateStudent(Student s, int rno) throws SQLException {

        String query = "update student set name = ?, marks = ?, gender = ? where rno = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, s.name);
        pst.setInt(2, s.marks);
        pst.setString(3, s.gender);
        pst.setInt(4, rno);

        return pst.executeUpdate();
    }

    public int deleteStudent(int rno) throws SQLException {

        String query = "delete from student where rno = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, rno);

        return pst.executeUpdate();
    }
}