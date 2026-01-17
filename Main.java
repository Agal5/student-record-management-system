import java.util.ArrayList;
import java.util.Scanner;
public class Main{
    static ArrayList<student>students=new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main (String args[]){
        while(true){
            System.out.println("---STUDENT RECORD MANAGEMENT SYSTEM--");
            System.out.println("1.Add Students");
            System.out.println("2. View Students");
            System.out.println("3.Update Students");
            System.out.println("4.Delete Students");
            System.out.println("5.Search Student");
            System.out.println("6.Exit");
            System.out.println("Enter your choice:");

            int choice = sc.nextInt();

            switch(choice){
                case 1:addStudent();break;
                case 2:viewStudents();break;
                case 3:updateStudents();break;
                case 4:deleteStudent();break;
                case 5:searchStudent();break;
                case 6:{
                    System.out.println("--GOODBYE--");
                    System.exit(0);
                }
                default:System.out.println("Invalid Choice!!");
            }
        }
    }
    
     static void addStudent(){
          System.out.print("Enter ID: ");
          int id = sc.nextInt();
          sc.nextLine();

          System.out.println("Enter Name: ");
          String name=sc.nextLine();

          System.out.println("Enter department: ");
          String dept=sc.nextLine();

          System.out.println("Enter Year: ");
          int year=sc.nextInt();

          System.out.println("Enter Email: ");
          String email=sc.nextLine();

          students.add(new student(id,name,dept,year,email));
          System.out.println("Student added Successfully!");

        }
        static void viewStudents(){
              if(students.isEmpty()){
                System.out.println("No students found");
                return;
            }
            System.out.println("\nID | Name | Department | Year | Email ");
            for(student s:students){
               System.out.println(s);
            }
        }

        static void updateStudents(){
           System.out.print("Enter ID to update: ");
           int id = sc.nextInt();
           sc.nextLine();

           for(student s : students){
                if(s.getId()==id){
                  System.out.print("New Name: ");
                  s.setName(sc.nextLine());

                  System.out.print("New Department: ");
                  s.setDepartment(sc.nextLine());

                  System.out.print("New Year: ");
                  s.setYear(sc.nextInt());
                  sc.nextLine();

                  System.out.print("New Email: ");
                  s.setEmail(sc.nextLine());

                  System.out.println("Student updated!");
                  return;
                }
            }
            System.out.println("Student Not Found");
        }
        static void deleteStudent() {
           System.out.print("Enter ID to delete: ");
           int id = sc.nextInt();

           boolean removed = students.removeIf(s -> s.getId() == id);

           if (removed)
             System.out.println("Student deleted.");
           else
              System.out.println("Student not found.");
        }
        static void searchStudent(){
            System.out.println("Enter student ID: ");
            int id = sc.nextInt();

            for(student s: students){
                if(s.getId()==id){
                    System.out.println("\nFound: "+s);
                    return;
                }
            }
            System.out.println("Students not found");

        }

    
}