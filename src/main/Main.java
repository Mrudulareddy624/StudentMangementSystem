package main;

import java.util.Scanner;

import service.StudentService;
import user.Admin;
import user.NormalUser;
import user.Person;



public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        int choice;

        do {

            System.out.println("\n===== LOGIN MENU =====");

            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            choice = sc.nextInt();
            switch (choice){
        		case 1:
        			Admin admin = new Admin("Mrudula");
        			admin.role();
        			int adminChoice;
        			do {
        				System.out.println("\n ******Admin******");
        				System.out.println("1.Add Student");
        				System.out.println("2.View Student");
        				System.out.println("3.update Student");
        				System.out.println("4.Delete Student");
        				System.out.println("5.Logout");
        				System.out.println("Enter Choices: ");
        				adminChoice=sc.nextInt();
        				switch (adminChoice) {

        					case 1:

        					service.addStudent();

        					break;

        				case 2:

        					service.ViewStudents();

        					break;

                case 3:
                    service.updataStudent();
                    break;

                case 4:
                    service.deleteStudent();
                    break;

                case 5:

                    System.out.println("Thank You");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (adminChoice != 5);
        break;
        case 2: 
        	NormalUser user=new NormalUser("Guest");
        	user.role();
        	int userChoice;
        	do {
        		System.out.println("\n*********User Menu***********");
        		System.out.println("1. View Student");
        		System.out.println("2. Logout");
        		System.out.println("Enter Choice: ");
        		userChoice =sc.nextInt();
        		switch(userChoice) {
        		case 1:
        			service.ViewStudents();
        			break;
        		case 2:
        			System.out.println("User Logout");
        			break;
        		default :
        			System.out.println("");
        				
        		}
        	}
        	while(userChoice != 2);
        		break;
        		case 3:
        			System.out.println("Thank you");
        			break;
        		default:
        			System.out.println("Invalid choice");
        	}
        }
        while(choice != 3);
        	sc.close();
    }
}
