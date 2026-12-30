import java.util.Scanner;
public class StudentManager {
	Student [] students=new Student[100];
	int count=0;
	Scanner sc=new Scanner(System.in);
	//create
	public void addStudent() {
		if(count==students.length) {
			System.out.println("Student Limit Reached!!");
			return ;
		}
		System.out.println("Enter Id :");
		int id=sc.nextInt();
		
		if(searchIndex(id)!=-1) {
			System.out.println("Id Already Exists!!");
			return;
		}
		sc.nextLine();
		System.out.println("Enter Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter Age:");
		int age=sc.nextInt();
		
		System.out.println("Enter Marks:");
		double marks=sc.nextDouble();
		
		if(age<=0|| marks<0|| marks>100) {
			System.out.println("Invalid Student Details!!");
			return;
		}
		students[count]=
				new Student(name,age,id,marks) ;
			count++;
			System.out.println("Student added Successfully!");		
		}
//Read
public void viewStudents() {
	if(count==0) {
		System.out.println("No students found!!");
		return;
	}
	for(int i=0;i<count;i++) {
		students[i].displayDetails();
	}
}
//Search
public int searchIndex(int id) {
	for(int i=0;i<count;i++) {
		if(students[i].getStudentId()==id) {
			return i;
		}
		
	}
	return -1;
	
}
public void searchstudent() {
	System.out.println("Enter student ID:");
	int id=sc.nextInt();
	int index=searchIndex(id);
	if(index!=-1) {
		students[index].displayDetails();
		
	}
	else {
		System.out.println("Student not found!");
	}
	
}
//update
public void updateStudent() {
	System.out.print("Enter Student ID: ");
    int id = sc.nextInt();

    int index = searchIndex(id);

    if (index != -1) {

        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        if (age <= 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid details!");
            return;
        }

        students[index].setName(name);
        students[index].setAge(age);
        students[index].setMarks(marks);

        System.out.println("Student updated successfully!");

    } else {

        System.out.println("Student not found!");
    }
}

// DELETE
public void deleteStudent() {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();

    int index = searchIndex(id);

    if (index != -1) {

        for (int i = index; i < count - 1; i++) {

            students[i] = students[i + 1];
        }

        students[count - 1] = null;

        count--;

        System.out.println("Student deleted successfully!");

    } else {

        System.out.println("Student not found!");
    }
}

// ADDITIONAL METHOD
public void calculateAverage() {

    if (count == 0) {
        System.out.println("No student records!");
        return;
    }

    double total = 0;

    for (int i = 0; i < count; i++) {

        total += students[i].getMarks();
    }

    System.out.println("Average Marks: " + total / count);
}
 
}
