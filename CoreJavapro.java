import java.util.*;

public class CoreJavapro {

    static class Student {
        private String name;
        private int ID;
        private int marks;

        public int getMarks() {
            return marks;
        }

        public void setMarks(int marks) {
            this.marks = marks;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getID() {
            return ID;
        }

        public void setID(int iD) {
            ID = iD;
        }
    }

    public static void main(String[] args) {

        System.out.println("*#-WELCOME TO STUDENT MANAGEMENT SYSTEM-#*");
        System.out.println("              -^-^-^-^-                     ");

        Scanner in = new Scanner(System.in);

        System.out.println();
        System.out.print("HOW MANY STUDENTS DO YOU WANT : ");
        int Q = in.nextInt();
        in.nextLine(); 

        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < Q; i++) {

            System.out.println("\nENTER STUDENT DETAILS");

            Student obj = new Student();

            System.out.print("1) ID : ");
            int id = in.nextInt();
            in.nextLine();

            System.out.print("2) NAME : ");
            String name = in.nextLine();

            System.out.print("3) MARKS : ");
            int marks = in.nextInt();
            in.nextLine();

            obj.setID(id);
            obj.setName(name);
            obj.setMarks(marks);

            students.add(obj);
        }

        System.out.println("\n++++++ STUDENT-RESULT ++++++\n");

        for (int i = 0; i < students.size(); i++) {

            Student s = students.get(i);

            System.out.println("ID : " + s.getID());
            System.out.println("NAME : " + s.getName());
            System.out.println("MARKS : " + s.getMarks());

            if (s.getMarks() > 35) {
                System.out.println("@ RESULT : PASS");
            } else {
                System.out.println("@ RESULT : FAIL");
            }

            System.out.println();
        }
    }
}