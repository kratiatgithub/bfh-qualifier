package com.example.bajaj_finserv.service;
import org.springframework.stereotype.Service;

@Service
public class SqlSolutionService {
	 public String solveSqlProblem(String regNo) {
	        // Extract last two digits
	        String lastTwoDigits = regNo.substring(regNo.length() - 2);
	        int lastDigits = Integer.parseInt(lastTwoDigits);
	        
	        if (lastDigits % 2 == 1) {
	            // Odd - Question 1
	            return solveQuestion1();
	        } else {
	            // Even - Question 2
	            return solveQuestion2();
	        }
	    }
	    
	    private String solveQuestion1() {
	        // Based on the Google Drive link for odd numbers
	        // You need to check the actual problem statement
	        return "SELECT e1.EMP_ID,\n"
	        		+ "       e1.FIRST_NAME,\n"
	        		+ "       e1.LAST_NAME,\n"
	        		+ "       d.DEPARTMENT_NAME,\n"
	        		+ "       COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT\n"
	        		+ "FROM EMPLOYEE e1\n"
	        		+ "JOIN DEPARTMENT d \n"
	        		+ "     ON e1.DEPARTMENT = d.DEPARTMENT_ID\n"
	        		+ "LEFT JOIN EMPLOYEE e2\n"
	        		+ "     ON e1.DEPARTMENT = e2.DEPARTMENT\n"
	        		+ "    AND e2.DOB > e1.DOB\n"
	        		+ "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME\n"
	        		+ "ORDER BY e1.EMP_ID DESC;\n"
	        		+ "";
	    }
	    
	    private String solveQuestion2() {
	        // Based on the Google Drive link for even numbers
	        return "SELECT e1.EMP_ID,\n"
	        		+ "       e1.FIRST_NAME,\n"
	        		+ "       e1.LAST_NAME,\n"
	        		+ "       d.DEPARTMENT_NAME,\n"
	        		+ "       COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT\n"
	        		+ "FROM EMPLOYEE e1\n"
	        		+ "JOIN DEPARTMENT d \n"
	        		+ "     ON e1.DEPARTMENT = d.DEPARTMENT_ID\n"
	        		+ "LEFT JOIN EMPLOYEE e2\n"
	        		+ "     ON e1.DEPARTMENT = e2.DEPARTMENT\n"
	        		+ "    AND e2.DOB > e1.DOB\n"
	        		+ "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME\n"
	        		+ "ORDER BY e1.EMP_ID DESC;\n"
	        		+ "";
	    }

}
