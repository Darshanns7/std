package smsprj.sms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class StudentRegistration {

	static	HashMap<Integer, Student> sms=new HashMap<Integer, Student>();
	static Scanner sc=new Scanner(System.in);
		
		void addStudent()
		{
		System.out.println("enter student details");
		System.out.println("enter student Id");
		int id=sc.nextInt();
		System.out.println("Enter Student name");
		String name=sc.next();
		System.out.println("Enter Student Usn");
		String Usn=sc.next();
		System.out.println("Enter Student sem");
		String sem=sc.next();
		System.out.println("Enter Student Email");
		String Email=sc.next();
		System.out.println("Enter Student Contact");
		long Contact=sc.nextLong();
		System.out.println("Enter Department Id");
		int deId=sc.nextInt();
		System.out.println("Enter Department name");
		String deptName=sc.next();
		Dept dpt=new Dept(id,deptName);
		Student std=new Student(id, name, Usn, deId, Email, Contact, dpt);
		if(!sms.containsKey(id))
		    sms.put(id, std);
		else
			System.out.println("student already registerd");
		}
		void removestudent(int stdId) {
			
			if(sms.containsKey(stdId))
				{
				sms.remove(stdId);
				}
			else
				System.out.println("no student by that id");
				}
		Student searchStd(int stdId)
		{
			return sms.get(stdId);
		}
		void printStd()
		{
			System.out.println(sms);
		}
		
		List<Student> searchByDept(String deptName){
			List<Student> ls=new ArrayList<Student>();
			for(Student std:sms.values()) {
				if(std.getStdDept().getDeptName().equalsIgnoreCase(deptName))
					ls.add(std);
			}
			return ls;
		}
		
			
		public static void main(String[] args) {
			StudentRegistration s=new StudentRegistration();
			Scanner in=new Scanner(System.in);
			while(true)
			{
				System.out.println("\n1 Add student");
				System.out.println("\n2 Remove student");
				System.out.println("\n3 Search student");
				System.out.println("\n4 Print student");
				System.out.println("\n5 search by department");
				System.out.println("\n6 Exit");
				System.out.println("Enter your choice");
				int ch=sc.nextInt();
				sc.nextLine();
				switch(ch)
				{
				case 1:
				{
					s.addStudent();
					break;
				}
				case 2:
				{
					System.out.println("enter the student id");
					int id=sc.nextInt();
					s.removestudent(id);
					break;
				}
				case 3:
				{
					System.out.println("enter the student id");
					int id=sc.nextInt();
					Student std=s.searchStd(id);
					if(std!=null)
					{
						System.out.println(std);
					}
					else
						System.out.println("no student found");
					break;
				}
				case 4:
				{
					s.printStd();
					break;
				}
				case 5:
				{
					System.out.println("enter the deptment");
					String deptId=sc.nextLine();
					List<Student> std=s.searchByDept(deptId);
					if(std!=null)
					{
						for(Student s1:std) {
						System.out.println(std);
						}
					}
					else
						System.out.println("no student found");
					break;
				}
				case 6:
				{
					System.out.println("Do you want to Exit");
					System.exit(0);
				}
				
			}}
		

	}

}
