package StudentSystem;

import java.io.File;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FileHandler {
	public boolean addStudent(Student s) throws Exception {
		ArrayList<Student> list = getAllStudents();
		for(int i=0;i<list.size();i++) {
			if(list.get(i).getId()==s.getId()) {
				System.out.println("ID exists slready");
				return false;
			}
				
			
		}
		//ArrayList<Student> list = new ArrayList<>();
		list.add(s);
		writeStudentss(list);
		return true;
		
	}
	
	public static ArrayList<Student> getAllStudents() throws FileNotFoundException, IOException, ClassNotFoundException{
		ObjectInputStream oss = new ObjectInputStream(new FileInputStream("student.dat"));
		ArrayList<Student> arr= (ArrayList<Student>)oss.readObject();
		oss.close();
		
		return arr;
	}
	
	public static void writeStudentss(ArrayList<Student> list) throws Exception {
		
		try {
		FileOutputStream fis = new FileOutputStream("student.dat");
		ObjectOutputStream oss = new ObjectOutputStream(fis);
		oss.writeObject(list);
		oss.close();
		fis.close();
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		
		
	}
	
	public static ArrayList<Student> viewAllStudent() throws Exception{
		ObjectInputStream oss = new ObjectInputStream(new FileInputStream("student.dat"));
		ArrayList<Student> arr= (ArrayList<Student>)oss.readObject();
		oss.close();
		
		return arr;
	}
	
	public static Student searchstudent(int id) throws Exception {
		ArrayList<Student> arr = getAllStudents();
		if(arr.size()==0) {
			System.out.println("no data");
		}
		for(int i=0;i<arr.size();i++) {
			if(arr.get(i).getId()==id) {
				return arr.get(i);
			}

		}
		return null;
	}
	public static boolean updatestudent(int id, Student updat) throws Exception {
		ArrayList<Student> list = getAllStudents();
		boolean found = false;
		for(int i=0;i<list.size();i++) {
			if(list.get(i).getId()==id) {
				found = true;
				list.set(i, updat);
			}
		}
		writeStudentss(list);
		
		return found;
	}
	
	public static void del(int id) throws Exception{
		ArrayList<Student> arr = getAllStudents();
		for(int i=0;i<arr.size();i++) {
			if(arr.get(i).getId()==id) {
				//found = true;
				arr.remove(i);
			}
		}
		writeStudentss(arr);
		//return true;
		
	}
	public static ArrayList<Student> getStudentsSortedByMarks() throws Exception{

	    ArrayList<Student> list = getAllStudents();

	    
	    for (int i = 0; i < list.size() - 1; i++) {
	        for (int j = 0; j < list.size() - i - 1; j++) {
	            if (list.get(j).getMarks() < list.get(j + 1).getMarks()) {

	                Student temp = list.get(j);
	                list.set(j, list.get(j + 1));
	                list.set(j + 1, temp);
	            }
	        }
	    }

	    return list;
	}

	

}
