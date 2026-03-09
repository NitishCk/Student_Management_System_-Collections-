package project.studentmanagementcollections;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		StudentManager sm = new StudentManager();
		
		Scanner sc = new Scanner(System.in);
		
		boolean exit = false;
		
		while(!exit) {
			System.out.println("\n----------Student Management System----------");
			System.out.println("1. Add New Student");
			System.out.println("2. Search a Student by Roll Number");
			System.out.println("3. Update Courses and Grades");
			System.out.println("4. Delete a Student");
			System.out.println("5. List All Students");
			System.out.println("6. Exit");
			System.out.print("\nEnter Your Choice - ");
			
			int choice = sc.nextInt();
			
			switch(choice) {
			
				case 1:
					System.out.print("Enter the Student Roll Number - ");
					int rollno = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter the Student Name - ");
					String name = sc.next();
					sm.addNewStudent(rollno, name);
					break;
					
				case 2:
					System.out.print("Enter the Student Roll Number - ");
					rollno = sc.nextInt();
					sm.searchStudent(rollno);
					break;
					
				case 3:
					if(sm.isEmpty() == true) {
						System.out.print("Students Records are Empty, Nothing to Update...!!!");
						break;
					}
					System.out.print("Enter the Student Roll Number - ");
					rollno = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter the Student Course - ");
					String course = sc.next();
					System.out.print("Enter the Student Grade - ");
					double grade = sc.nextDouble();
					sm.updateStudentDetails(rollno, course, grade);
					break;
					
				case 4:
					if(sm.isEmpty() == true) {
						System.out.print("Students Records are Empty, Nothing to Delete...!!!");
						break;
					}
					System.out.print("Enter the Student Roll Number - ");
					rollno = sc.nextInt();
					sm.deleteStudent(rollno);
					break;
					
				case 5:
					sm.listAllStudents();
					break;
					
				case 6:
					exit = true;
					System.out.println("------Thank You------");
					break;
					
				default : 
					System.out.println("Enter a Valid Selection...!!!");
					break;
			}
		}

	}

}


