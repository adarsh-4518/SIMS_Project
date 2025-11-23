// File: src/java/com/sims/controller/StudentServlet.java

package com.sims.controller;

import com.sims.model.Student;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// @WebServlet annotation maps the Servlet to the URL pattern /StudentServlet
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    
    // Static list to store students (in-memory, replaces database for this project)
    private static final List<Student> studentList = new ArrayList<>();
    
    // Initial data for testing (optional)
    static {
        studentList.add(new Student("Alice Smith", "101", Arrays.asList("Java", "DBMS")));
        studentList.add(new Student("Bob Johnson", "102", Arrays.asList("OS", "Networking")));
    }

    // Handles requests submitted via the HTML form (POST method)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Accept Form Values (Simple Inputs)
        String name = request.getParameter("studentName");
        String regNumber = request.getParameter("regNumber");
        
        // 2. Accept Multiple Form Values (List Box/Checkboxes)
        // getParameterValues() is used for elements with multiple selections
        String[] subjectsArray = request.getParameterValues("subject");
        
        // Convert array to a List for the Student object
        List<String> subjects = (subjectsArray != null) ? Arrays.asList(subjectsArray) : new ArrayList<>();
        
        // Create new Student object and add it to the static list
        Student newStudent = new Student(name, regNumber, subjects);
        studentList.add(newStudent);
        
        // Redirect to the GET method to display the updated list (PRG pattern)
        response.sendRedirect("StudentServlet?action=list");
    }

   // Handles requests for displaying the student list (GET method)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Student List</title>");
        
       // --- START CSS STYLING FOR THE TABLE PAGE ---
out.println("<style>");
out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #e9ecef; color: #333; margin: 20px; text-align: center; }");
out.println("h1 { color: #0056b3; border-bottom: 3px solid #0056b3; padding-bottom: 10px; display: inline-block; margin-bottom: 30px; }");

// --- TABLE IMPROVEMENT ---
out.println("table { width: 90%; margin: 0 auto; border-collapse: separate; border-spacing: 0; border-radius: 8px; overflow: hidden; box-shadow: 0 6px 15px rgba(0, 0, 0, 0.1); background-color: #ffffff; }");
out.println("th, td { padding: 15px; text-align: left; }");
out.println("th { background-color: #007bff; color: white; text-transform: uppercase; letter-spacing: 1px; font-size: 14px; }");

// Adding a subtle line to separate rows
out.println("td { border-top: 1px solid #dee2e6; }"); 
out.println("tr:nth-child(even) { background-color: #f8f9fa; }");
out.println("tr:hover { background-color: #e2e6ea; transition: background-color 0.2s; }");
// -------------------------

out.println(".hello-sir { color: #dc3545; font-weight: 700; margin-left: 10px; font-size: 0.9em;}"); // Slightly bolder red for emphasis
out.println("p { margin-top: 30px; }");
out.println("p a { color: #28a745; text-decoration: none; font-weight: bold; font-size: 1.1em; }");
out.println("p a:hover { text-decoration: underline; }");
out.println("</style>");
// --- END CSS STYLING ---
        
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Current Student Roster</h1>");
        
        if (studentList.isEmpty()) {
            out.println("<p>No students have been added yet.</p>");
        } else {
            // Print the table structure
            out.println("<table>");
            out.println("<tr><th>Reg. No.</th><th>Name</th><th>Subjects Enrolled</th></tr>");
            
            // Loop through the list and print details for each student
            for (Student student : studentList) {
                out.println("<tr>");
                out.println("<td>" + student.getRegistrationNumber() + "</td>");
                
                // Applying the CSS class to 'Hello Sir'
                out.println("<td>" + student.getName() + " <span class='hello-sir'>**Hello Sir**</span></td>"); 
                
                String subjectString = String.join(", ", student.getSubjects());
                out.println("<td>" + subjectString + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
        }
        
        out.println("<p><a href=\"index.html\">← Add Another Student</a></p>");
        out.println("</body>");
        out.println("</html>");
    }
}