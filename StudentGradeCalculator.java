/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.api;


import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        //input -get the no of subject and marks for each
        System.out.println("Enter the total no of subjects:");
        int totalSubjects=scanner.nextInt();
        
        int totalMarks=0;
        
        for(int i=1 ;i<= totalSubjects ;i++){
            System.out.println("Enter marks obtained in sibject:"+i+"(out of 100):");
            int marks=scanner.nextInt();
            
            //validate input marks
            while(marks <0 || marks >100){
                System.out.println("Invalid marks! Please enter between 0 and 100:");
                marks=scanner.nextInt();
            }
            
            //2. calculate total percentage
            totalMarks += marks;
             
        }
        
        //3. calculate average percentage
        double averagePercentage =(double) totalMarks / totalSubjects;
        
        //4.grade calculation
        char grade;
        if(averagePercentage >= 90){
            grade ='A';
        }else if (averagePercentage >= 80){
            grade='B';
        }else if (averagePercentage >= 70){
            grade='C';
        }else if (averagePercentage >=60){
            grade='D';
        }else {
            grade='F';
        }
        
        //5.display results
        System.out.println("\n ---RESULTS--- ");
        System.out.println("Total Marks Obtained:" +totalMarks + "/"  +(totalSubjects *100));
        System.out.println("Average Percentage:" +averagePercentage);
        System.out.println("Assigned Grade:"+grade);
        
        scanner.close();
        
            
    }
    
}
