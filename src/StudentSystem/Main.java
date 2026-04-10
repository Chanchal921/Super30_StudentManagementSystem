package StudentSystem;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        FileHandler fh = new FileHandler();
        while(true) {
        	System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sorted data as per marks");
            System.out.println("7. Exit");
            
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch(choice) {
            case 1: 
            	System.out.println("Enter Student Id");
            	int id = sc.nextInt();
            	sc.nextLine();
            	System.out.println("Enter student name");
            	String name = sc.nextLine();
            	System.out.println("Eneter student marks");
            	float marks = sc.nextFloat();
            	if(name.isEmpty() || marks<0 || marks >100) {
            		System.out.println("you didnt eneter student name or marks enetity is bet 0-100");
            		break;
            	}
            	Student s = new Student(id,name,marks);
            	if(fh.addStudent(s)) {
            		System.out.println("Student added succesfully");
            	}else {
            		System.out.println("Student not added");
            	}
            	break;
            case 2:
            	//fh.viewAllStudent();
            	ArrayList<Student> list = fh.viewAllStudent();
            	if(list.size()==0) {
            		System.out.println("No record found");
            	}
            	for(int i=0;i<list.size();i++) {
            		System.out.println(list.get(i).toString());
            	}
            	break;
            case 3:
            	System.out.println("Enter id to search record");
            	int search = sc.nextInt();
            	
            	Student ans = fh.searchstudent(search);
            	
            	if(ans!=null) {
            		System.out.println(ans);
            	}else {
            		System.out.println("Data not found");
            	}
            	break;
            case 4:
            	System.out.println("Enter student id to update");
            	int idd = sc.nextInt();
            	Student check = fh.searchstudent(idd);
            	if(check==null) {
            		System.out.println("Id doesnt exist for update");	
            		break;
            	}
            	
            	sc.nextLine(); // clear leftover newline

            	System.out.println("Enter new name: ");
            	String newName = sc.nextLine();

            	System.out.println("Enter new marks: ");
            	float newMarks = sc.nextFloat();

                if (newName.isEmpty() || newMarks < 0 || newMarks > 100) {
                    System.out.println("Invalid input!");
                    break;
                }
                Student upd = new Student(idd,newName,newMarks);
                boolean ok = fh.updatestudent(idd, upd);
                if(ok) {
                	System.out.println("Data updated");
                	
                }else {
                	System.out.println("Data not updated");
                }
                break;
            case 5:
            	System.out.println("Enter id to delte the record");
            	int delid = sc.nextInt();
            	Student checkk = fh.searchstudent(delid);
            	if(checkk==null) {
            		System.out.println("Id doesnt exist for delete");	
            		break;
            	}
            	
            	fh.del(delid);
            	System.out.println("record deleted");
            	break;
            case 6:
            	
            case 7:
            	return;
            	

            	default : System.out.println("entered invalid choice");
            	
            	
            
            }
            System.out.println("End of program");

        }
        
    }

}
