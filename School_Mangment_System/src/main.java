public class main {
    
public static void main(String[] args) {
        Person p = new Person("Omar", "Ahmed", 19, "omar@gmail.com");
        System.out.println(p);

        Student s = new Student(
                "Omar",
                "Ahmed",
                21,
                "omar@student.com",
                "STD123",
                "Computer Science",
                3.5
        );

        System.out.println(s);
    }
}
