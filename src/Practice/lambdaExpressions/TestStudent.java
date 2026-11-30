package Practice.lambdaExpressions;

public class TestStudent {
	public static void main(String[] args) {
		Student s1 = new Student(37, "Ayush", 99);
		Student s2 = new Student(21, "Aman", 98);
		GetStudentMaxMark stu = (stu1, stu2) -> {
			if (stu1.getMark() > stu2.getMark()) {
				return stu1;
			} else {
				return stu2;
			}
		};
		System.out.println("The student which have max mark is :- ");
		Student s3 = stu.getData(s1, s2);
		System.out.println(s3.getId() + " " + s3.getName() + " " + s3.getMark());

	}

}
