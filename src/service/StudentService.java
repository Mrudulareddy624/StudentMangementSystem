package service;
import java.util.ArrayList;
import java.util.Scanner;
import model.Student;

public class StudentService {
	ArrayList<Student> list = new ArrayList<>();
	Scanner sc=new Scanner(System.in);
	public void addStudent() {
		System.out.println("Enter ID:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name");
		String name=sc.nextLine();
		System.out.println("Age: ");
		int age=sc.nextInt();
		Student s=new Student(id, name, age);
		list.add(s);
		System.out.println("Student Added Successfully");
	}
	public void ViewStudents() {
		if(list.isEmpty()) {
			System.out.println("No Students Found");
			return;
		}
		for(Student s: list) {
			s.display();
		}
	}
	public void updataStudent() {
		
	}
	public void deleteStudent() {
		
	}
}
