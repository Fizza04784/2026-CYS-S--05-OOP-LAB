//TASK 1



//class  Student{
//    String name;
//    int rollNo;
//
//    public Student(String name, int rollNo) {
//        this.name = name;
//        this.rollNo = rollNo;
//    }
//
//    public void setName(String n) {
//        name = n;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setRollNo(int r) {
//        rollNo = r;
//    }
//
//    public int getRollNo() {
//        return rollNo;
//    }
//
//    public static void main(String[] args) {
//        Student s = new Student();
//
//        s.setName("Ali");
//        s.setRollNo(101);
//
//        System.out.println(s.getName());
//        System.out.println(s.getRollNo());
//    }
//}











//TASK 2




//class LAB05 {
//    private String name;
//    private int age;
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public LAB05(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//}
//
//public class LAB_05 {
//    public static void main(String[] args) {
//        LAB05 n = new LAB05("fizza", 20);
//
//        System.out.println(n.getName());
//        System.out.println(n.getAge());
//    }
//}




//task 3




//import java.util.Scanner;
//
//class Book {
//    String title;
//    int shelfNumber;
//
//    Book(String title, int shelfNumber) {
//        this.title = title;
//        this.shelfNumber = shelfNumber;
//    }
//}
//
//public class LAB_05{
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("Enter number of books: ");
//        int n = input.nextInt();
//        input.nextLine();
//
//        for (int i = 1; i <= n; i++) {
//            System.out.print("Enter book title: ");
//            String title = input.nextLine();
//
//            System.out.print("Enter shelf number: ");
//            int shelf = input.nextInt();
//            input.nextLine();
//
//            Book b = new Book(title, shelf);
//
//            System.out.println("Book Title: " + b.title);
//            System.out.println("Shelf Number: " + b.shelfNumber);
//        }
//
//        input.close();
//    }
//}

