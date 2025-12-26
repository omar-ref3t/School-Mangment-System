
public class Person {

    private String name;
    private String address;
    private int age;
    private String email;

    public Person() {}

    public Person(String name, String address, int age, String email) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.email = email;

    }
     public String getname() {
        return name;
    }
    public void Setname() {

        this.name=name;
    }
    public String getaddress(){
        return address;
    }
    public void Setaddress(){
        this.address=address;
    }
      public int getage(){
        return age;
    }
    public void age(){
        this.age=age;
    }
    public String getemail(){
        return email;
    }
    public void email(){
        this.email=email;
    }
 @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';

    }}

