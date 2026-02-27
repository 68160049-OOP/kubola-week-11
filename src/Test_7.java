public class Test_7 {
    public static void main(String[] args) {
        Employee_7 e1 = new Employee_7();
        Customer_7 c1 = new Customer_7();
        Fullname_7 f1 = new Fullname_7();
        Fullname_7 f2 = new Fullname_7();

        f1.setFirstname("Jane");
        f1.setLastname("Smith");
        f2.setFirstname("Robert");
        f2.setLastname("Peterson");

        e1.setId(111);
        e1.setName(f2);
        e1.setSalary(20000);

        c1.setId(101);
        c1.setName(f1);
        c1.setTel("0879208767");

        System.out.println(c1.getId() + " " + c1.getName().getFirstname() + " " + c1.getName().getLastname() + " " + c1.getTel());
        System.out.println(e1.getId() + " " + e1.getName().getFirstname() + " " + e1.getName().getLastname() + " " + e1.getSalary());
    }
}