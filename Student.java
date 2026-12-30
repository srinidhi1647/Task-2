public class Student extends Person{
	private int studentId;
	private double marks;
	
	public Student(String name,int age,int studentId,double marks) {
		super(name,age);
		this.studentId=studentId;
		this.marks=marks;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		
		this.studentId=studentId;
	}
	
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	@Override
	void displayDetails() {
		System.out.println("ID :"+ studentId);
		System.out.println("Name:"+ getName());
		System.out.println("Age:"+getAge());
		System.out.println("Marks :"+ marks);
		System.out.println("-------------------------");
		
		
		
	}
	

}

