//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Animal animal=new Animal("Puppy");
////        animal.setName("Dolly");
//        animal.eat();
//        animal.makeNoise();
//        animal.sleep();
//        animal.roam();
//        System.out.println();
//
//        Cat cat=new Cat("jessy");
//        cat.jump();
//        cat.eat();
//        cat.makeNoise();

//        Address address=new Address("Andhra Pradesh","Tadipatri",515411);
        Address address=new Address();
        address.setCity("Tadipatri");
        address.setState("Andhra Pradesh");
        address.setPin(515411);

        System.out.println("--- Employee Profile---");
//        Employee employee=new Employee("vamsi",22,address,279992,"Backend Developer",60_000);
        Employee employee=new Employee();
        employee.setName("vamsi Krishna");
        employee.setAge(22);
        employee.setAddress(address);
        employee.setEmpCode(279992);
        employee.setDesignation("Java Developer");
        employee.setSalary(60_000.00f);

        employee.displayInfo();
        employee.applyForLeave();
        System.out.println();

        System.out.println("---Student Profile---");
//        Student student=new Student("krishna",20,address,92,"B.Tech");
        Student student=new Student();
        student.setName("Krishna Reddy");
        student.setAge(20);
        student.setAddress(address);
        student.setRollNo(9024);
        student.setGrade("B");
        student.displayInfo();



    }
}