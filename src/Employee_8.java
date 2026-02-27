public class Employee_8 {
    private int id;
    private Fullname_8 name;
    private double salary;

    public void setId(int id) { this.id = id; }
    public int getId() { return id; }
    public void setName(Fullname_8 name) { this.name = name; }
    public Fullname_8 getName() { return name; }
    public void setSalary(double s) { this.salary = s; }
    public double getSalary() { return salary; }

    public void display() {
        System.out.print(id + " ");
        name.display(); // เรียกใช้ display ของ Fullname_8
        System.out.println(" " + salary);
    }
}